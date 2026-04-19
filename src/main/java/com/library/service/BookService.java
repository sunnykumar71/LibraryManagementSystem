package com.library.service;

import com.library.dto.BookRequest;
import com.library.dto.BookResponse;
import com.library.entity.Book;

import java.util.List;

public interface BookService {

    BookResponse addBook(BookRequest request);

    List<Book> getAllBooks();

    Book getBookById(Long id);

    BookResponse updateBook(Long id, BookRequest book);

    void deleteBook(Long id);

    List<Book> getAvailableBooks();
}