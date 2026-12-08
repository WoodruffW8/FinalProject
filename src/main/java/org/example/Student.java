package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student.
 * Each student has an automatically generated ID,
 * personal information, a department, and registered courses.
 */
@Getter
@Setter
@EqualsAndHashCode
public class Student {

    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    /**
     * Creates a Student object with an automatically generated ID.
     *
     * @param studentName the student's name
     * @param gender the student's gender
     * @param address the student's address
     * @param department the student's department
     */
    public Student(String studentName, Gender gender,
                   Address address, Department department) {

        this.studentId = String.format("S%06d", nextId);
        nextId++;

        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Registers the student in a course.
     *
     * @param course the course to register
     * @return true if registration succeeds, otherwise false
     */
    public boolean registerCourse(Course course) {

        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Drops a course from the student's registered courses.
     *
     * @param course the course to drop
     * @return true if the course is dropped, otherwise false
     */
    public boolean dropCourse(Course course) {

        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    /**
     * Returns a simplified description of the student.
     *
     * @return student ID, student name, and department name
     */
    public String toSimplifiedString() {
        return studentId + " - "
                + studentName + " - "
                + department.getDepartmentName();
    }

    /**
     * Returns a string representation of the student.
     *
     * @return student information
     */
    @Override
    public String toString() {

        String courses = "";

        for (Course course : registeredCourses) {
            courses += course.toSimplifiedString() + "\n";
        }

        return "Student ID: " + studentId
                + "\nStudent Name: " + studentName
                + "\nGender: " + gender
                + "\nAddress: " + address
                + "\nDepartment: " + department
                + "\nRegistered Courses:\n" + courses;
    }
}