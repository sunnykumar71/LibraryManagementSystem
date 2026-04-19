package com.library.mapper;

import com.library.dto.BookRequest;
import com.library.dto.BookResponse;
import com.library.entity.Book;

public class BookMapper {

    public static Book toEntity(BookRequest dto) {
        return Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .available(true)
                .build();
    }

    public static BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getAvailable()
        );
    }
}