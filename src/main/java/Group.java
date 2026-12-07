package main.java;

import java.util.Objects;

/**
 * A fixed-capacity collection of students with stable, contiguous indexes.
 */
public class Group {
    private static final int DEFAULT_MAX_SIZE = 10;

    private int size;
    private final int maxSize;
    private final Student[] students;

    /** Creates an empty group with the given positive capacity. */
    public Group(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size must be greater than 0");
        }
        this.maxSize = maxSize;
        this.students = new Student[maxSize];
    }

    /** Creates an empty group with the default capacity. */
    public Group() {
        this(DEFAULT_MAX_SIZE);
    }

    /** Creates a group containing one student. */
    public Group(Student student, int maxSize) {
        this(maxSize);
        addStudent(student);
    }

    /** Creates a group containing one student with the default capacity. */
    public Group(Student student) {
        this(student, DEFAULT_MAX_SIZE);
    }

    /**
     * Creates a group containing the supplied students.
     *
     * @throws NullPointerException if the array or any of its entries is null
     * @throws IllegalArgumentException if the capacity is invalid or too small
     */
    public Group(Student[] students, int maxSize) {
        this(maxSize);
        Objects.requireNonNull(students, "Students cannot be null");
        if (students.length > maxSize) {
            throw new IllegalArgumentException("Number of students exceeds maximum size");
        }
        for (int i = 0; i < students.length; i++) {
            Objects.requireNonNull(students[i], "Students cannot contain null");
        }

        System.arraycopy(students, 0, this.students, 0, students.length);
        this.size = students.length;
    }

    /** Creates a group containing the supplied students with the default capacity. */
    public Group(Student[] students) {
        this(students, DEFAULT_MAX_SIZE);
    }

    /** Returns the number of students currently in the group. */
    public int size() {
        return size;
    }

    /** Returns the name of the student at a current group index. */
    public String getStudentName(int index) {
        return getStudent(index).getName();
    }

    /** Returns the ID of the student at a current group index. */
    public String getStudentId(int index) {
        return getStudent(index).getId();
    }

    /** Returns the maximum number of students this group can contain. */
    public int getMaxSize() {
        return maxSize;
    }

    /**
     * Returns the student at a current group index.
     *
     * @throws IndexOutOfBoundsException if the index is outside {@code 0..size() - 1}
     */
    public Student getStudent(int index) {
        checkStudentIndex(index);
        return students[index];
    }

    /**
     * Adds a non-null student to the next available index.
     *
     * @throws IllegalArgumentException if the group is full
     * @throws NullPointerException if {@code student} is null
     */
    public void addStudent(Student student) {
        if (size == maxSize) {
            throw new IllegalArgumentException("Group is full");
        }
        students[size] = Objects.requireNonNull(student, "Student cannot be null");
        size++;
    }

    /**
     * Removes the student at {@code index} and shifts later students left.
     *
     * @param index index of a current member, from {@code 0} to {@code size() - 1}
     * @throws IndexOutOfBoundsException if the index does not identify a current member
     */
    public void removeStudentByIndex(int index) {
        checkStudentIndex(index);
        int studentsToShift = size - index - 1;
        System.arraycopy(students, index + 1, students, index, studentsToShift);
        students[--size] = null;
    }

    private void checkStudentIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Student index out of bounds: " + index);
        }
    }

    public void RemoveStudent(Student student) {
        for (int i = 0; i < size; i++) {
            if (students[i].equals(student)) {
                removeStudentByIndex(i);
            }
        }
    }
}
