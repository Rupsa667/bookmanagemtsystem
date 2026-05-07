package com.example.config;

import com.example.dto.BookDto;
import com.example.entity.Book;


public class Converter {
    public static BookDto entityToDto(Book book) {
        return new BookDto(
                book.getId(),
                book.getPublisher(),
                book.getPrice()
        );
    }

    public static Book dtoToEntity(BookDto bookdto) {
        return new Book(
                bookdto.getId(),
                bookdto.getPublisher(),
                bookdto.getPrice()
        );
    }
}
