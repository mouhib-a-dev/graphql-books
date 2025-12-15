package com.example.graphql_books.service;

import com.example.graphql_books.entity.Author;
import com.example.graphql_books.entity.Book;
import com.example.graphql_books.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Book> getLastBooks(int count) {
        List<Book> allBooks = bookRepository.findAll();
        int size = allBooks.size();
        return allBooks.subList(Math.max(0, size - count), size);
    }

    public Book createBook(String title, Integer pageCount, Long authorId) {
        Author author = authorService.getAuthorById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Book book = new Book();
        book.setTitle(title);
        book.setPageCount(pageCount);
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public boolean deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Book> updateBook(Long id, String title, Integer
            pageCount) {
        return bookRepository.findById(id).map(book -> {
            if (title != null) book.setTitle(title);
            if (pageCount != null) book.setPageCount(pageCount);
            return bookRepository.save(book);
        });
    }
    public int countBooksByAuthor(Long authorId) {
        return bookRepository.countByAuthorId(authorId);
    }

    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

}