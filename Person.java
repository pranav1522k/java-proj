package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Abstract Person demonstrating inheritance and abstraction.
 */
public abstract class Person {
    private final String id;
    protected String fullName;
    protected String email;
    protected LocalDateTime createdAt;

    // Immutable nested value class for Name could be added here.
    public Person(String fullName, String email) {
        this.id = UUID.randomUUID().toString();
        this.fullName = fullName;
        this.email = email;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public abstract String profile();
}
