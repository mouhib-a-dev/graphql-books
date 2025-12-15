package com.example.graphql_books.resolver;

import com.example.graphql_books.entity.Author;
import com.example.graphql_books.entity.Book;
import com.example.graphql_books.service.AuthorService;
import com.example.graphql_books.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MutationResolver {
    private final BookService bookService;
    private final AuthorService authorService;

    @MutationMapping
    public Author createAuthor(@Argument String firstName, @Argument String
            lastName) {
        return authorService.createAuthor(firstName, lastName);
    }

    @MutationMapping
    public Book createBook(@Argument String title,
                           @Argument Integer pageCount,
                           @Argument Long authorId) {
        return bookService.createBook(title, pageCount, authorId);
    }

    @MutationMapping
    public Boolean deleteBook(@Argument Long id) {
        return bookService.deleteBook(id);
    }

    @MutationMapping
    public Book updateBook(@Argument Long id,
                           @Argument String title,
                           @Argument Integer pageCount) {
        return bookService.updateBook(id, title, pageCount).orElse(null);
    }
}