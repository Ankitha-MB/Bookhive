package com.bookhive.repository;

import com.bookhive.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Search by Title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search by Author
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Search by Genre (your REAL field)
    List<Book> findByGenreIgnoreCase(String genre);
}
