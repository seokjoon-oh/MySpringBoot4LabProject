package com.inspirecamp7.myspringboot4lab.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class BookDTO {

    // 도서 생성 요청 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "Book title is required")
        private String title;

        @NotBlank(message = "Book author is required")
        private String author;

        @NotBlank(message = "ISBN is required")
        private String isbn;

        @NotNull(message = "Price is required")
        @Min(value = 0, message = "Price cannot be negative")
        private Integer price;

        @NotNull(message = "Publish date is required")
        private LocalDate publishDate;

        public Book toEntity() {
            Book book = new Book();

            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            book.setPrice(price);
            book.setPublishDate(publishDate);

            return book;
        }
    }

    // 도서 수정 요청 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        @Size(min = 1, message = "Book title cannot be empty")
        private String title;

        @Size(min = 1, message = "Book author cannot be empty")
        private String author;

        @Min(value = 0, message = "Price cannot be negative")
        private Integer price;

        private LocalDate publishDate;
    }

    // 도서 응답 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse from(Book book) {
            return BookResponse.builder().id(book.getId()).title(book.getTitle()).author(book.getAuthor()).isbn(book.getIsbn()).price(book.getPrice()).publishDate(book.getPublishDate()).build();
        }
    }
}