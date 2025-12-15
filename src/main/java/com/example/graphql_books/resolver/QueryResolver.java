package com.example.graphql_books.resolver;

import com.example.graphql_books.entity.Author;
import com.example.graphql_books.entity.Book;
import com.example.graphql_books.service.AuthorService;
import com.example.graphql_books.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;
@Controller
@RequiredArgsConstructor
public class QueryResolver {
    private final BookService bookService;
    private final AuthorService authorService;

    @QueryMapping
    public List<Book> books() {
        return bookService.getAllBooks();
    }

    @QueryMapping
    public Book book(@Argument Long id) {
        return bookService.getBookById(id).orElse(null);
    }

    @QueryMapping
    public List<Author> authors() {
        return authorService.getAllAuthors();
    }

    @QueryMapping
    public Author author(@Argument Long id) {
        return authorService.getAuthorById(id).orElse(null);
    }

    @QueryMapping
    public List<Book> lastBooks(@Argument int count) {
        return bookService.getLastBooks(count);
    }

    @QueryMapping
    public Integer countBooksByAuthor(@Argument Long authorId) {
        return bookService.countBooksByAuthor(authorId);
    }

    @QueryMapping
    public List<Book> searchBooks(@Argument String keyword) {
        return bookService.searchBooks(keyword);
    }
}
