package com.example.graphql_books.repository;

import com.example.graphql_books.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    int countByAuthorId(Long authorId);
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}