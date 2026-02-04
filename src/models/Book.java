package models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Book {
    private UUID id;
    private String title;
    private Author author;
    private boolean available;
    private LocalDateTime insertAt;
    private LocalDateTime updateAt;

    public Book(String title, Author author, boolean available) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.author = author;
        this.available = available;
        this.insertAt = LocalDateTime.now();
    }

    public void setAvailable(Boolean available) {
        this.available = available;
        this.updateAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public boolean getAvailable() {
        return available;
    }
}
