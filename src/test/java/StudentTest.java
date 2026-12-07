package test.java;

import main.java.Student;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    /** The constructor retains the supplied name and ID for its getters. */
    @Test
    public void createsStudentAndExposesItsValues() {
        Student student = new Student("Shimon Sushan", "123456");
        assertEquals("Shimon Sushan", student.getName());
        assertEquals("123456", student.getId());
    }

    /** An empty ID is invalid. */
    @Test
    public void rejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> new Student("Shimon Sushan", ""));
    }

    /** A null ID is invalid. */
    @Test
    public void rejectsNullId() {
        assertThrows(NullPointerException.class, () -> new Student("Shimon Sushan", null));
    }

    /** A null name is invalid. */
    @Test
    public void rejectsNullName() {
        assertThrows(NullPointerException.class, () -> new Student(null, "123456"));
    }

    /** An empty name is invalid. */
    @Test
    public void rejectsEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Student("", "123456"));
    }
}
