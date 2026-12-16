package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a course with assignments, registered students, and final scores
 */
@Getter
@Setter
@EqualsAndHashCode
public class Course {

    private String courseId;
    private String courseName;
    private double credits;
    private Department department;

    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    private static int nextId = 1;

    /**
     * Creates course with an automatically generated ID
     * @param courseName the name of the course
     * @param credits the number of credits
     * @param department the department of the course
     */
    public Course(String courseName, double credits, Department department) {

        this.courseId = "C-" + department.getDepartmentId()
                + "-" + String.format("%02d", nextId);

        nextId++;

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;

        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Checks if all assignment weights add up to 100
     * @return true if assignment weights total 100, otherwise false
     */
    public boolean isAssignmentWeightValid() {

        double totalWeight = 0;

        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }

        return totalWeight == 100;
    }

    /**
     * Registers a student in the course
     * and adds null scores for assignments and final score
     * @param student the student to register
     * @return true if registerd if not false
     */
    public boolean registerStudent(Student student) {

        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * Calculates the weighted average for each student
     * @return an array containing each student's average
     */
    public int[] calcStudentsAverage() {

        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {

            double total = 0;

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * Adds an assignment to the course
     * and adds null scores for registered students
     * @param assignmentName the name of the assignment
     * @param weight the assignment weight
     * @return true after the assignment is added
     */
    public boolean addAssignment(String assignmentName, double weight) {

        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random assignment scores
     * and calculates each student's final score
     */
    public void generateScores() {

        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays all student scores in a formatted table
     */
    public void displayScores() {

        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%20s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {

            System.out.printf("%20s",
                    registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment.getScores().get(i));
            }

            System.out.printf("%15s%n", finalScores.get(i));
        }
        System.out.printf("%20s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }
        System.out.println();
    }

    /**
     * Returns the course ID, name, credits, and department name
     * @return simplified course information
     */
    public String toSimplifiedString() {
        return courseId + " - "
                + courseName + " - "
                + credits + " - "
                + department.getDepartmentName();
    }

    /**
     * Returns all course information
     * @return course information
     */
    @Override
    public String toString() {

        String students = "";

        for (Student student : registeredStudents) {
            students += student.toSimplifiedString() + "\n";
        }
        return "Course ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nCredits: " + credits
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments: " + assignments
                + "\nRegistered Students:\n" + students
                + "Assignment Weight Valid: "
                + isAssignmentWeightValid();
    }
}