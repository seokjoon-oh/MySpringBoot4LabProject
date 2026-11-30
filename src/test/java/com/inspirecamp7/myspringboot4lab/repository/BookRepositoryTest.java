package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    private Book createBook1() {
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.of(2025, 5, 7));
        return book;
    }

    private Book createBook2() {
        Book book = new Book();
        book.setTitle("JPA 프로그래밍");
        book.setAuthor("박둘리");
        book.setIsbn("9788956746432");
        book.setPrice(35000);
        book.setPublishDate(LocalDate.of(2025, 4, 30));
        return book;
    }

    // 1. 도서 등록 테스트
    @Test
    @Transactional
    void testCreateBook() {

        Book book = createBook1();

        Book addedBook = bookRepository.save(book);

        assertThat(addedBook).isNotNull();
        assertThat(addedBook.getId()).isNotNull();
        assertThat(addedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(addedBook.getAuthor()).isEqualTo("홍길동");
        assertThat(addedBook.getIsbn()).isEqualTo("9788956746425");
        assertThat(addedBook.getPrice()).isEqualTo(30000);
        assertThat(addedBook.getPublishDate()).isEqualTo(LocalDate.of(2025, 5, 7));
    }

    // 2. ISBN으로 도서 조회 테스트
    @Test
    @Transactional
    void testFindByIsbn() {

        bookRepository.save(createBook1());
        String isbn = "9788956746425";

        Optional<Book> optionalBook = bookRepository.findByIsbn(isbn);

        assertThat(optionalBook.isPresent()).isTrue();

        Book book = optionalBook.get();

        assertThat(book.getIsbn()).isEqualTo(isbn);
        assertThat(book.getTitle()).isEqualTo("스프링 부트 입문");

        optionalBook.ifPresent(b -> System.out.println(b.getTitle()));
    }

    // 3. 저자명으로 도서 목록 조회 테스트
    @Test
    @Transactional
    void testFindByAuthor() {

        bookRepository.save(createBook1());
        bookRepository.save(createBook2());

        String author = "홍길동";

        List<Book> books = bookRepository.findByAuthor(author);

        assertThat(books).hasSize(1);

        for (Book book : books) {
            assertThat(book.getAuthor()).isEqualTo(author);
            assertThat(book.getTitle()).isEqualTo("스프링 부트 입문");

            System.out.println(book.getTitle());
        }
    }

    // 4. 도서 정보 수정 테스트
    @Test
    @Transactional
    void testUpdateBook() {

        bookRepository.save(createBook1());

        Book book = bookRepository.findByIsbn("9788956746425").orElseThrow(() -> new RuntimeException("Book Not Found"));

        book.setPrice(32000);
        bookRepository.flush();

        assertThat(book.getPrice()).isEqualTo(32000);
    }

    // 5. 도서 삭제 테스트
    @Test
    @Transactional
    void testDeleteBook() {

        bookRepository.save(createBook2());

        String isbn = "9788956746432";

        Book book = bookRepository.findByIsbn(isbn).orElseThrow(() -> new RuntimeException("Book Not Found"));

        bookRepository.delete(book);

        assertThat(bookRepository.findByIsbn(isbn)).isEmpty();
    }
}