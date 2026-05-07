package com.example.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class BookDto {
    private Long id;
    private String publisher;
    private Double price;

    public BookDto(String publisher, Double price) {
        this.publisher = publisher;
        this.price = price;
    }
}
