package com.example.config;

import com.example.entity.Book;
import com.example.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@AllArgsConstructor
public class DataLoader implements CommandLineRunner {

    private  final BookRepository bookRepository;
    @Override
    public void run(String... args) throws Exception {
        bookRepository.saveAll(
                List.of(
                Book.builder().publisher("a").price(200.0).build(),
                Book.builder().publisher("b").price(100.0).build(),
                Book.builder().publisher("c").price(250.0).build()
        ));
    }
}
