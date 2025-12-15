package com.example.graphql_books.config;

import com.example.graphql_books.entity.Author;
import com.example.graphql_books.entity.Book;
import com.example.graphql_books.repository.AuthorRepository;
import com.example.graphql_books.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
// Créer des auteurs
        Author author1 = new Author();
        author1.setFirstName("Jean-François");
        author1.setLastName("Dupont");
        authorRepository.save(author1);
        Author author2 = new Author();
        author2.setFirstName("Marlène");
        author2.setLastName("Martin");
        authorRepository.save(author2);
// Créer des livres
        Book book1 = new Book();
        book1.setTitle("L'oeil et le mot");
        book1.setPageCount(240);
        book1.setAuthor(author1);
        bookRepository.save(book1);
        Book book2 = new Book();
        book2.setTitle("En route pour les étoiles");
        book2.setPageCount(320);
        book2.setAuthor(author2);
        bookRepository.save(book2);
        Book book3 = new Book();
        book3.setTitle("Le mystère du temps");
        book3.setPageCount(180);
        book3.setAuthor(author1);
        bookRepository.save(book3);
        System.out.println("✅ Données initiales chargées !");
    }
}