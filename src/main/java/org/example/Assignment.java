package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents an assignment in a course
 * Each assignment has an automatic generated ID
 * name, weight, list of student scores
 */
@Getter
@ToString
@EqualsAndHashCode
public class Assignment {

    private final String assignmentId;

    @Setter
    private String assignmentName;

    @Setter
    private double weight;

    private final List<Integer> scores;

    private static int nextId = 1;

    /**
     * Creates an Assignment object
     *
     * @param assignmentName the name of the assignment
     * @param weight the percentage weight of the assignment
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;

        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score of the assignment
     *
     * @return the average score
     */
    public double calcAssignmentAvg() {
        if (scores.isEmpty()) {
            return 0;
        }

        int total = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                total += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) total / count;
    }

    /**
     * Generates 1 random score for each student score entry
     * The score range depends on a random number from 0 to 10
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {

            int n = random.nextInt(11);
            int score;

            if (n == 0) {
                score = random.nextInt(60);

            } else if (n == 1 || n == 2) {
                score = random.nextInt(10) + 60;

            } else if (n == 3 || n == 4) {
                score = random.nextInt(10) + 70;

            } else if (n >= 5 && n <= 8) {
                score = random.nextInt(10) + 80;

            } else {
                score = random.nextInt(11) + 90;
            }

            scores.set(i, score);
        }
    }
}
