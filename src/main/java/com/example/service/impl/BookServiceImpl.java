package com.example.service.impl;

import com.example.config.Converter;
import com.example.dto.BookDto;
import com.example.entity.Book;
import com.example.exception.BookNotFoundException;
import com.example.repository.BookRepository;
import com.example.service.BookService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private ModelMapper modelMapper;
    @Override
    public BookDto addBook(BookDto bookDto) {
//        Book book=Converter.dtoToEntity(bookDto);
//        Book saved=bookRepository.save(book);
//        return Converter.entityToDto(saved);
      //  return Converter.entityToDto(bookRepository.save(Converter.dtoToEntity(bookDto)));
return modelMapper.map(bookRepository.save(modelMapper.map(bookDto,Book.class)),BookDto.class);
    }

    @Override
    public List<BookDto> getAllBooks() {
        //return bookRepository.findAll().stream().map(m->Converter.entityToDto(m)).toList();
       // return bookRepository.findAll().stream().map(Converter::entityToDto).toList();
    return bookRepository.findAll().stream().map(b->modelMapper.map(b,BookDto.class)).toList();
    }

    @Override
    public Optional<BookDto> getABookById(Long id) {
        //return bookRepository.findById(id).map(Converter::entityToDto);
        return bookRepository.findById(id).map(b->modelMapper.map(b,BookDto.class));
    }

    @Override
    public BookDto updateBook(Long id, BookDto bookDto) {
   Book book=bookRepository.findById(id).orElseThrow(()->new BookNotFoundException(" Book with id "+id+" is not present"));
   book.setPublisher(book.getPublisher());
   book.setPrice(book.getPrice());
   //return Converter.entityToDto(bookRepository.save(book));
        return modelMapper.map(bookRepository.save(modelMapper.map(bookDto,Book.class)),BookDto.class);
    }
    @Override
    public String deleteBook(Long id) {
       Book b=bookRepository.findById(id).orElseThrow(()->new BookNotFoundException("Sorry Book with id:"+id+" is not present"));
        bookRepository.delete(b);
       return "The Book with id "+id+" has been deleted from DB";
    }
}


