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

    /** Creates reusable students and groups for each independent test. */
    @BeforeEach
    public void setUp() {
        group = new Group();
        student1 = new Student("Shimon Sushan", "123456");
        student2 = new Student("Israel Israeli", "789012");
        student3 = new Student("Yossi Hamazleg", "345678");
        students = new Student[]{student1, student2};
        threeStudents = new Student[]{student1, student2, student3};
    }


    /** A newly created group has no members. */
    @Test
    public void createEmptyGroup() {
        assertEquals(0, group.size());
    }

    /** The configured capacity and the first student's details are exposed. */
    @Test
    public void exposesStudentDetailsAndMaximumCapacity() {
        Group groupWithOneStudent = new Group(student1, 2);

        assertEquals(2, groupWithOneStudent.getMaxSize());
        assertEquals(student1.getName(), groupWithOneStudent.getStudentName(0));
        assertEquals(student1.getId(), groupWithOneStudent.getStudentId(0));
    }

    /** The single-student constructor stores its student at index zero. */
    @Test
    public void createGroupWithOneStudent() {
        Group groupWithOneStudent = new Group(student1, 2);
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    /** The array constructor preserves the supplied students' order. */
    @Test
    public void createGroupWithStudents() {
        Group groupWithStudents = new Group(threeStudents, 3);
        assertEquals(3, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
        assertEquals(student3, groupWithStudents.getStudent(2));
    }

    /** A group cannot be created with a non-positive capacity. */
    @Test
    public void createGroupWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(0));
        assertThrows(IllegalArgumentException.class, () -> new Group(-1));
    }

    /** The single-student constructor rejects a non-positive capacity. */
    @Test
    public void createGroupWithOneStudentWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(student1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Group(student1, -1));
    }

    /** The array constructor rejects a non-positive capacity. */
    @Test
    public void createGroupWithStudentsWithInvalidMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(students, 0));
        assertThrows(IllegalArgumentException.class, () -> new Group(students, -1));
    }

    /** Construction fails when the supplied members exceed the capacity. */
    @Test
    public void createGroupWithStudentsExceedMaxSize() {
        assertThrows(IllegalArgumentException.class, () -> new Group(students, 1));
    }

    /** The single-student constructor rejects a null student. */
    @Test
    public void createGroupWithNullStudent() {
        assertThrows(NullPointerException.class, () -> new Group((Student) null));
    }

    /** The array constructor rejects a null student array. */
    @Test
    public void createGroupWithNullStudents() {
        assertThrows(NullPointerException.class, () -> new Group((Student[]) null));
    }

    /** The array constructor rejects null entries within the student array. */
    @Test
    public void createGroupWithNullStudentInArray() {
        assertThrows(NullPointerException.class, () -> new Group(new Student[]{student1, null}));
    }

    /** Adding a student appends it after the group's existing members. */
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

    /** A failed addition to a full group leaves its membership unchanged. */
    @Test
    public void addStudentToGroupExceedMaxSize() {
        Group groupWithOneStudent = new Group(student1, 1);
        assertThrows(IllegalArgumentException.class, () -> groupWithOneStudent.addStudent(student2));
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    /** A new member is appended at the end after a middle member is removed. */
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

    /** A null addition fails without changing existing membership. */
    @Test
    public void addNullStudentToGroup() {
        Group groupWithOneStudent = new Group(student1);
        assertThrows(NullPointerException.class, () -> groupWithOneStudent.addStudent(null));
        assertEquals(1, groupWithOneStudent.size());
        assertEquals(student1, groupWithOneStudent.getStudent(0));
    }

    /** Removing a member decreases the size and makes its old index invalid. */
    @Test
    public void removeStudentFromGroup() {
        Group groupWithStudents = new Group(students);
        assertEquals(2, groupWithStudents.size());
        groupWithStudents.removeStudentByIndex(1);
        assertEquals(1, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(1));
    }

    /** Removing a middle member shifts later students left without reordering them. */
    @Test
    public void removeStudentFromMiddleOfGroup() {
        Group groupWithThreeStudents = new Group(threeStudents);
        assertEquals(3, groupWithThreeStudents.size());
        groupWithThreeStudents.removeStudentByIndex(1);
        assertEquals(2, groupWithThreeStudents.size());
        assertEquals(student1, groupWithThreeStudents.getStudent(0));
        assertEquals(student3, groupWithThreeStudents.getStudent(1));
    }

    /** Removing from an empty group fails and leaves it empty. */
    @Test
    public void removeStudentFromEmptyGroup() {
        Group groupWithEmptyStudents = new Group();
        assertEquals(0, groupWithEmptyStudents.size());
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithEmptyStudents.removeStudentByIndex(0));
        assertEquals(0, groupWithEmptyStudents.size());
    }

    /** Removing the only member leaves no accessible students. */
    @Test
    public void removeLastStudentFromGroup() {
        Group groupWitOneStudent = new Group(student1);
        assertEquals(1, groupWitOneStudent.size());
        groupWitOneStudent.removeStudentByIndex(0);
        assertEquals(0, groupWitOneStudent.size());
        assertThrows(IndexOutOfBoundsException.class, () -> groupWitOneStudent.getStudent(0));
    }

    /** Removing the final indexed member preserves all earlier members. */
    @Test
    public void removeStudentFromTheLastIndex() {
        Group groupWithThreeStudents = new Group(threeStudents);
        assertEquals(3, groupWithThreeStudents.size());
        groupWithThreeStudents.removeStudentByIndex(2);
        assertEquals(2, groupWithThreeStudents.size());
        assertEquals(student1, groupWithThreeStudents.getStudent(0));
        assertEquals(student2, groupWithThreeStudents.getStudent(1));
    }

    /** A negative removal index fails without changing the group. */
    @Test
    public void removeStudentWithNegativeIndex() {
        Group groupWithStudents = new Group(students);
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.removeStudentByIndex(-1));
        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    /** A removal index equal to the group size fails without changing it. */
    @Test
    public void removeStudentWithIndexOutOfBounds() {
        Group groupWithStudents = new Group(students);
        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.removeStudentByIndex(2));
        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    /** Removing a member by student removes that member and keeps the others. */
    @Test
    public void removeStudentByStudent() {
        Group groupWithStudents = new Group(threeStudents);

        groupWithStudents.RemoveStudent(student2);

        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student3, groupWithStudents.getStudent(1));
    }

    /** Removing a non-member leaves the group's contents and size unchanged. */
    @Test
    public void removeStudentNotInGroupLeavesGroupUnchanged() {
        Group groupWithStudents = new Group(students);
        Student studentNotInGroup = new Student("Not a member", "999999");

        groupWithStudents.RemoveStudent(studentNotInGroup);

        assertEquals(2, groupWithStudents.size());
        assertEquals(student1, groupWithStudents.getStudent(0));
        assertEquals(student2, groupWithStudents.getStudent(1));
    }

    /** Student lookup rejects negative indexes. */
    @Test
    public void getStudentRejectsNegativeIndex() {
        Group groupWithStudents = new Group(students);

        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(-1));
    }

    /** Student lookup rejects an index equal to the current group size. */
    @Test
    public void getStudentRejectsIndexAtSize() {
        Group groupWithStudents = new Group(students);

        assertThrows(IndexOutOfBoundsException.class, () -> groupWithStudents.getStudent(2));
    }
}
