package com.bookhive.service;

import com.bookhive.model.Book;
import com.bookhive.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book updateBook(Long id, Book updated) {
        Book book = repo.findById(id).orElse(null);
        if (book == null) return null;

        book.setTitle(updated.getTitle());
        book.setAuthor(updated.getAuthor());
        book.setGenre(updated.getGenre());
        book.setQuantity(updated.getQuantity());

        return repo.save(book);
    }

    public boolean deleteBook(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
