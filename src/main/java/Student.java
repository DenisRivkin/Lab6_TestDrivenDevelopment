package main.java;

import java.util.Objects;

/** A student with a non-empty name and ID. */
public class Student {
    private final String name;
    private final String id;

    /**
     * Creates a student.
     *
     * @throws NullPointerException if the name or ID is null
     * @throws IllegalArgumentException if the name or ID is empty
     */
    public Student(String name, String id) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(id, "ID cannot be null");
        if (name.isEmpty() || id.isEmpty()) {
            throw new IllegalArgumentException("Name and ID cannot be empty");
        }

        this.name = name;
        this.id = id;
    }

    /** Returns this student's name. */
    public String getName() {
        return name;
    }

    /** Returns this student's ID. */
    public String getId() {
        return id;
    }
}
