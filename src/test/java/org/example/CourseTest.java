package org.example;

import org.example.Assignment;
import org.example.Course;
import org.example.Department;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    public void testConstructor() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming one", 3.0, department);

        assertNotNull(course.getCourseId());
        assertEquals("Programming One", course.getCourseName());
        assertEquals(3.0, course.getCredits());
        assertEquals(department, course.getDepartment());
        assertTrue(course.getAssignments().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getFinalScores().isEmpty());
    }

    @Test
    public void testAddAssignment() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        assertTrue(course.addAssignment("Midterm", 40));
        assertEquals(1, course.getAssignments().size());
        assertEquals("Midterm",
                course.getAssignments().get(0).getAssignmentName());
    }

    @Test
    public void testAssignmentWeightValid() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 60);

        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    public void testAssignmentWeightInvalid() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 50);

        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    public void testRegisterStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        course.addAssignment("Midterm", 50);
        course.addAssignment("Final", 50);

        Address address = new Address(
                123,
                "Main Street",
                "Montreal",
                Province.QC,
                "A1B2C3"
        );

        Student student = new Student(
                "john smith",
                Gender.MALE,
                address,
                department
        );

        assertTrue(course.registerStudent(student));

        assertTrue(course.getRegisteredStudents().contains(student));
        assertTrue(student.getRegisteredCourses().contains(course));

        for (Assignment assignment : course.getAssignments()) {
            assertEquals(1, assignment.getScores().size());
            assertNull(assignment.getScores().get(0));
        }

        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
    }

    @Test
    public void testDuplicateStudentRegistration() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        Address address = new Address(
                123,
                "Main Street",
                "Montreal",
                Province.QC,
                "A1B2C3"
        );

        Student student = new Student(
                "John Smith",
                Gender.MALE,
                address,
                department
        );

        assertTrue(course.registerStudent(student));
        assertFalse(course.registerStudent(student));

        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    public void testCalculateStudentAverage() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3.0, department);

        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 60);

        Address address = new Address(
                123,
                "Main Street",
                "Montreal",
                Province.QC,
                "A1B2C3"
        );

        Student student = new Student(
                "John Smith",
                Gender.MALE,
                address,
                department
        );

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertEquals(86, averages[0]);
    }
}
