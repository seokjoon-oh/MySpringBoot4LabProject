package com.inspirecamp7.myspringboot4lab.service;

import com.inspirecamp7.myspringboot4lab.dto.BookDTO;
import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.exception.BusinessException;
import com.inspirecamp7.myspringboot4lab.exception.ErrorCode;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // 1. 도서 등록
    @Transactional
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request) {

        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        Book book = request.toEntity();
        Book savedBook = bookRepository.save(book);

        return BookDTO.BookResponse.from(savedBook);
    }

    // 2. 전체 도서 조회
    public List<BookDTO.BookResponse> getAllBooks() {

        return bookRepository.findAll().stream().map(BookDTO.BookResponse::from).toList();
    }

    // 3. ID로 도서 조회
    public BookDTO.BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND, "Book", "id", id));

        return BookDTO.BookResponse.from(book);
    }

    // 4. ISBN으로 도서 조회
    public BookDTO.BookResponse getBookByIsbn(String isbn) {

        Book book = bookRepository.findByIsbn(isbn).orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND, "Book", "ISBN", isbn));

        return BookDTO.BookResponse.from(book);
    }

    // 5. 저자별 도서 조회
    public List<BookDTO.BookResponse> getBooksByAuthor(String author) {

        return bookRepository.findByAuthor(author).stream().map(BookDTO.BookResponse::from).toList();
    }

    // 6. 도서 수정
    @Transactional
    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id).orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND, "Book", "id", id));

        if (request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }

        if (request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        return BookDTO.BookResponse.from(existBook);
    }

    // 7. 도서 삭제
    @Transactional
    public void deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND, "Book", "id", id);
        }

        bookRepository.deleteById(id);
    }
}