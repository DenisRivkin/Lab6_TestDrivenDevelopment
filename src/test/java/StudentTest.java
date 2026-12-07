package test.java;

import main.java.Student;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void createsStudentAndExposesItsValues() {
        Student student = new Student("Shimon Sushan", "123456");
        assertEquals("Shimon Sushan", student.getName());
        assertEquals("123456", student.getId());
    }

    @Test
    public void rejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> new Student("Shimon Sushan", ""));
    }

    @Test
    public void rejectsNullId() {
        assertThrows(NullPointerException.class, () -> new Student("Shimon Sushan", null));
    }

    @Test
    public void rejectsNullName() {
        assertThrows(NullPointerException.class, () -> new Student(null, "123456"));
    }

    @Test
    public void rejectsEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Student("", "123456"));
    }
}
