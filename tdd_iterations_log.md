# TDD Process Iterations

All iterations of the TDD process are defined in the table below.

| **Description of iteration** | **Changed class** | **Changed method/ lines in method** |
| :--- | :--- | :--- |
| Add test for creating a valid student and getting name and ID | `StudentTest.java` | `testStudent()` |
| Add `Student` constructor and getters for name and ID | `Student.java` | `Student(String, String)` (lines 7, 15–17), `getName()` (lines 18–20), `getId()` (lines 21–23) |
| Add test for creating a student with an empty ID | `StudentTest.java` | `testStudentWithEmptyId_throwsIllegalArgumentException()` |
| Add validation to throw `IllegalArgumentException` when ID is empty | `Student.java` | Lines 11–13 in `Student(String, String)` |
| Add test for creating a student with a `null` ID | `StudentTest.java` | `testStudentWithNullId_ThrowsNullPointerException()` |
| Add validation to throw `NullPointerException` when ID is `null` | `Student.java` | Lines 8–10 in `Student(String, String)` |
| Add test for creating a student with a `null` name | `StudentTest.java` | `testStudentWithNullName_ThrowsNullPointerException()` |
| Add validation to throw `NullPointerException` when name is `null` | `Student.java` | Lines 8–10 in `Student(String, String)` |
| Add test for creating a student with an empty name | `StudentTest.java` | `testStudentWithEmptyName_throwsIllegalArgumentException()` |
| Add validation to throw `IllegalArgumentException` when name is empty | `Student.java` | Lines 11–13 in `Student(String, String)` |
| Add test for creating an empty group | `GroupTest.java` | `setUp()`, `createEmptyGroup()` |
| Add default `Group` constructor and `size()` method | `Group.java` | `Group()` (lines 7–10), `size()` (lines 17–19) |
| Add test for creating a group with an array of students | `GroupTest.java` | `setUp()`, `CreateGroupWithStudents()` |
| Add overloaded `Group` constructor accepting `Student[]` | `Group.java` | `Group(Student[])` (lines 12–15) |
| Refactor `Group` constructors to share capacity validation and initialize students consistently | `Group.java` | `Group(int)`, `Group(Student, int)`, `Group(Student[], int)` |
| Reject `null` students in the constructor array and add a regression test | `Group.java`, `GroupTest.java` | `Group(Student[], int)`, `createGroupWithNullStudentInArray()` |
| Validate group indexes in one helper and shift array entries when removing a student | `Group.java`, `GroupTest.java` | `checkStudentIndex()`, `getStudent()`, `removeStudent()` |
| Add tests for group accessors, invalid getter indexes, add-after-remove behavior, and unchanged state after invalid removals | `GroupTest.java` | `exposesStudentDetailsAndMaximumCapacity()`, `getStudentRejectsNegativeIndex()`, `getStudentRejectsIndexAtSize()`, `addingStudentAfterRemovalUsesNextAvailableIndex()`, `removeStudentWithNegativeIndex()`, `removeStudentWithIndexOutOfBounds()` |
| Correct the three-student test setup and ensure invalid-capacity test methods run | `GroupTest.java` | `setUp()`, `createGroupWithOneStudentWithInvalidMaxSize()`, `createGroupWithStudentsWithInvalidMaxSize()` |
| Make student fields immutable and document public class and method behavior | `Student.java`, `Group.java` | `Student` fields and constructor; `Group` class, constructors, accessors, and mutators |