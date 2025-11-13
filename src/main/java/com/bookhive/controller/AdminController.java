package com.bookhive.controller;

import com.bookhive.model.Book;
import com.bookhive.model.User;
import com.bookhive.repository.BookRepository;
import com.bookhive.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:8015")
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public AdminController(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    // 📚 GET All Books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // 📚 ADD Book
    @PostMapping("/books")
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    // 📚 UPDATE Book
    @PutMapping("/books/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {

        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        existing.setTitle(updatedBook.getTitle());
        existing.setAuthor(updatedBook.getAuthor());
        existing.setGenre(updatedBook.getGenre());
        existing.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(existing);
    }

    // 📚 DELETE Book
    @DeleteMapping("/books/{id}")
    public Map<String, Object> deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return Map.of("deleted", id);
    }

    // 👥 GET All Users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
