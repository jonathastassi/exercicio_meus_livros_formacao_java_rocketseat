package models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Loan {
    private UUID id;
    private Book book;
    private String clientName;
    private LocalDateTime loanDate;
    private LocalDateTime dueDate;

    public Loan(Book book, String clientName, LocalDateTime loanDate) {
        this.id = UUID.randomUUID();
        this.book = book;
        this.clientName = clientName;
        this.loanDate = loanDate;
    }

    public void setDueDate() {
        this.dueDate = LocalDateTime.now();
    }
}
