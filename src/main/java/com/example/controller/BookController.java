package com.example.controller;

import com.example.dto.BookDto;
import com.example.exception.BookNotFoundException;
import com.example.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDto> createBook(@RequestBody BookDto bookDto) {
        return ResponseEntity.ok(bookService.addBook(bookDto));
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBookFromDb() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("{id}")
    public ResponseEntity<BookDto> getABookFromDb(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getABookById(id).orElseThrow(() -> new BookNotFoundException(" Book with id " + id + " is not present")));
    }

    @PutMapping("{id}")
    public ResponseEntity<BookDto> createBook(@PathVariable Long id, @RequestBody BookDto bookDto) {
        return ResponseEntity.ok(bookService.updateBook(id, bookDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> createBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.deleteBook(id));
    }
}
