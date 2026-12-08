package org.example;

import org.example.Assignment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AssignmentTest {

    @Test
    public void testConstructor() {
        Assignment assignment = new Assignment("Midterm", 30);

        assertNotNull(assignment.getAssignmentId());
        assertEquals("Midterm", assignment.getAssignmentName());
        assertEquals(30, assignment.getWeight());
        assertTrue(assignment.getScores().isEmpty());
    }

    @Test
    public void testAverageWithScores() {
        Assignment assignment = new Assignment("Midterm", 30);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(70);

        assertEquals(80.0, assignment.calcAssignmentAvg());
    }

    @Test
    public void testAverageIgnoresNullScores() {
        Assignment assignment = new Assignment("Midterm", 30);

        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        assertEquals(90.0, assignment.calcAssignmentAvg());
    }

    @Test
    public void testAverageEmptyScores() {
        Assignment assignment = new Assignment("Midterm", 30);

        assertEquals(0.0, assignment.calcAssignmentAvg());
    }

    @Test
    public void testGenerateRandomScores() {
        Assignment assignment = new Assignment("Midterm", 30);

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }
}
