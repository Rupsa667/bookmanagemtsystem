package com.example.service;

import com.example.dto.BookDto;

import java.util.List;
import java.util.Optional;

public interface BookService  {
     BookDto addBook(BookDto bookDto);
      List<BookDto> getAllBooks();
     Optional<BookDto>getABookById(Long id);
      BookDto updateBook(Long id,BookDto bookDto);
     String deleteBook(Long id);
}
