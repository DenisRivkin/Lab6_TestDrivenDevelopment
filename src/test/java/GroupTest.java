package test.java;

import main.java.Group;
import main.java.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class GroupTest {
    private Group group;
    private Student[] students;
    private Student[] threeStudents;
    private Student student1;
    private Student student2;
    private Student student3;

    @BeforeEach
    public void setUp() {
        group = new Group();
        student1 = new Student("Shimon Sushan", "123456");
        student2 = new Student("Israel Israeli", "789012");
        student3 = new Student("Yossi Hamazleg", "345678");
        students = new Student[]{student1, student2};
        threeStudents = new Student[]{student1, student2, student3};
    }


    @Test
    public void createEmptyGroup() {
        assertEquals(0, group.size());
    }

    @Test
    public void exposesStudentDetailsAndMaximumCapacity() {
        Group groupWithOneStudent = new Group(student1, 2);

        assertEquals(2, groupWithOneStudent.getMaxSize());
        assertEquals(student1.getName(), groupWithOneStudent.getStudentName(0));
        assertEquals(student1.getId(), groupWithOneStudent.getStudentId(0));
    }

    @Test
    public void createGroupWithOneStudent() {
        Group groupWithOneStudent = new Group(student1, 2);
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    @Test
    public void createGroupWithStudents() {
        Group groupWithStudents = new Group(threeStudents, 3);
        assertEquals(3, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
        assertEquals(student3, groupWithStudents.getStudent(2));
    }

    @Test
    public void createGroupWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(0));
        assertThrows(IllegalArgumentException.class, () -> new Group(-1));
    }

    @Test
    public void createGroupWithOneStudentWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(student1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Group(student1, -1));
    }

    @Test
    public void createGroupWithStudentsWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(students, 0));
        assertThrows(IllegalArgumentException.class, () -> new Group(students, -1));
    }

    @Test
    public void createGroupWithStudentsExceedMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(students, 1));
    }

    @Test
    public void createGroupWithNullStudent() {
        assertThrows(NullPointerException.class, () -> new Group((Student) null));
    }

    @Test
    public void createGroupWithNullStudents() {
        assertThrows(NullPointerException.class, () -> new Group((Student[]) null));
    }

    @Test
    public void createGroupWithNullStudentInArray() {
        assertThrows(NullPointerException.class, () -> new Group(new Student[]{student1, null}));
    }

    @Test
    public void addStudentToGroup() {
        Group groupWithOneStudent = new Group(student1);
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
        groupWithOneStudent.addStudent(student2);
        assertEquals(2, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
        assertEquals(student2, groupWithOneStudent.getStudent(1));
    }

    @Test
    public void addStudentToGroupExceedMaxSize() {
        Group groupWithOneStudent = new Group(student1, 1);
        assertThrows(IllegalArgumentException.class, () -> groupWithOneStudent.addStudent(student2));
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    @Test
    public void addingStudentAfterRemovalUsesNextAvailableIndex() {
        Group groupWithStudents = new Group(threeStudents);
        groupWithStudents.removeStudentByIndex(1);

        groupWithStudents.addStudent(student2);

        assertEquals(3, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student3, groupWithStudents.getStudent(1));
        assertEquals(student2, groupWithStudents.getStudent(2));
    }

    @Test
    public void addNullStudentToGroup() {
        Group groupWithOneStudent = new Group(student1);
        assertThrows(NullPointerException.class, () -> groupWithOneStudent.addStudent(null));
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    @Test
    public void removeStudentFromGroup() {
        Group groupWithStudents = new Group(students);
        assertEquals(2, groupWithStudents.size());
        groupWithStudents.removeStudentByIndex(1);
        assertEquals(1, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(1));
    }

    @Test
    public void removeStudentFromMiddleOfGroup() {
        Group groupWithThreeStudents = new Group(threeStudents);
        assertEquals(3, groupWithThreeStudents.size());
        groupWithThreeStudents.removeStudentByIndex(1);
        assertEquals(2, groupWithThreeStudents.size());
        assertEquals(student1, groupWithThreeStudents.getStudent(0));
        assertEquals(student3, groupWithThreeStudents.getStudent(1));
    }

    @Test
    public void removeStudentFromEmptyGroup() {
        Group groupWithEmptyStudents = new Group();
        assertEquals(0, groupWithEmptyStudents.size());
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithEmptyStudents.removeStudentByIndex(0));
        assertEquals(0, groupWithEmptyStudents.size());
    }

    @Test
    public void removeLastStudentFromGroup() {
        Group groupWitOneStudent = new Group(student1);
        assertEquals(1, groupWitOneStudent.size());
        groupWitOneStudent.removeStudentByIndex(0);
        assertEquals(0, groupWitOneStudent.size());
        assertThrows(IndexOutOfBoundsException.class, () -> groupWitOneStudent.getStudent(0));
    }

    @Test
    public void removeStudentFromTheLastIndex() {
        Group groupWithThreeStudents = new Group(threeStudents);
        assertEquals(3, groupWithThreeStudents.size());
        groupWithThreeStudents.removeStudentByIndex(2);
        assertEquals(2, groupWithThreeStudents.size());
        assertEquals(student1, groupWithThreeStudents.getStudent(0));
        assertEquals(student2, groupWithThreeStudents.getStudent(1));
    }

    @Test
    public void removeStudentWithNegativeIndex() {
        Group groupWithStudents = new Group(students);
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.removeStudentByIndex(-1));
        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    @Test
    public void removeStudentWithIndexOutOfBounds() {
        Group groupWithStudents = new Group(students);
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.removeStudentByIndex(2));
        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    @Test
    public void removeStudentByStudent() {
        Group groupWithStudents = new Group(threeStudents);

        groupWithStudents.RemoveStudent(student2);

        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student3, groupWithStudents.getStudent(1));
    }

    @Test
    public void removeStudentNotInGroupLeavesGroupUnchanged() {
        Group groupWithStudents = new Group(students);
        Student studentNotInGroup = new Student("Not a member", "999999");

        groupWithStudents.RemoveStudent(studentNotInGroup);

        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    @Test
    public void getStudentRejectsNegativeIndex() {
        Group groupWithStudents = new Group(students);

        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(-1));
    }

    @Test
    public void getStudentRejectsIndexAtSize() {
        Group groupWithStudents = new Group(students);

        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(2));
    }
}
