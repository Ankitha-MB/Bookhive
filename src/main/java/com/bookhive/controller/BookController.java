package com.bookhive.controller;

import com.bookhive.model.Book;
import com.bookhive.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "*")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Book book) {
        Book updated = service.updateBook(id, book);
        if (updated == null) return ResponseEntity.badRequest().body("Book Not Found");
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean deleted = service.deleteBook(id);
        if (!deleted) return ResponseEntity.badRequest().body("Book Not Found");
        return ResponseEntity.ok("Deleted");
    }
}
