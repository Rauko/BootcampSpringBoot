package com.bootcamp.springboot.book;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final String defaultAuthor;

    public BookService(BookRepository bookRepository,
                       @Value("${library.default-author}") String defaultAuthor) {
        this.bookRepository = bookRepository;
        this.defaultAuthor = defaultAuthor;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book create(Book book) {
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            book.setAuthor(defaultAuthor);
        }

        return bookRepository.save(book);
    }
}
