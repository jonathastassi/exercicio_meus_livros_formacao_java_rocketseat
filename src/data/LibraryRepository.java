package data;

import models.Author;
import models.Book;
import models.Loan;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

public class LibraryRepository {
    private List<Book> books;
    private List<Author> authors;
    private List<Loan> loans;

    public LibraryRepository() {
        this.authors = List.of(
                new Author("João", LocalDate.of(1963, 7, 7)),
                new Author("Antonio", LocalDate.of(1941, 10, 3)),
                new Author("Jonathas", LocalDate.of(1992, 12, 22))
                );

        this.books = List.of(
                new Book("Código Limpo", this.authors.get(0), false),
                new Book("Algum livro", this.authors.get(2), true),
                new Book("Outro Livro", this.authors.get(1), true),
                new Book("Algum outro livro", this.authors.get(0), false)
                );

        this.loans = new ArrayList<>();

        this.loans.add(new Loan(this.books.get(1), "Some name", LocalDateTime.of(2024,12,20, 20, 20)));
        this.loans.add(new Loan(this.books.get(2), "Some another name", LocalDateTime.of(2024,11,20, 20, 20)));
        this.loans.add(new Loan(this.books.get(0), "Some name", LocalDateTime.of(2024,10,20, 20, 20)));
    }

    public List<Book> getBooks() {
        return books;
    }

    public void saveLoan(String bookId, String clientName) {
        UUID id = UUID.fromString(bookId);

        Book book = getBooks().stream()
                .filter(bookItem -> bookItem.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Book not found: " + bookId));

        book.setAvailable(false);

        Loan loan = new Loan(
                book,
                clientName,
                LocalDateTime.now()
        );

        this.loans.add(loan);
    }
}
