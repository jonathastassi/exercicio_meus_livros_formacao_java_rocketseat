package models;

import java.time.LocalDate;
import java.util.UUID;

public class Author {
    private UUID id;
    private String name;
    private LocalDate birthDate;

    public Author(String name, LocalDate birthDate) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }
}
