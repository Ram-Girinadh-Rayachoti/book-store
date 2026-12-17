package com.example.bookstore.repository;

import com.example.bookstore.entity.Author;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Rank authors by sold copies across all their books; Pageable limits the result to the top k.
    @Query("""
            SELECT a
            FROM Book b JOIN b.author a
            GROUP BY a.id, a.name
            ORDER BY SUM(b.soldCount) DESC
            """)
    List<Author> findTopAuthors(Pageable pageable);
}
