package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average of all the assignments
     * @return the average of the total average of all assignments
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        for (int i = 0; i < scores.size(); i++) {
          sum += scores.get(i);
        }

        return sum / scores.size();
    }

    /**
     * generates a random score for every student based on a random number generated
     */
    public void generateRandomScore() {
        Random random = new Random();
        int score;
        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(0,11);
            if (number == 0) {
                score = random.nextInt(0,61);
                scores.set(i,score);
            }
            if (number == 1 || number == 2) {
                score = random.nextInt(60,71);
                scores.set(i,score);
            }
            if (number == 3 || number == 4) {
                score = random.nextInt(70,80);
                scores.set(i,score);
            }
            if (number == 5 || number == 6 || number == 7 || number == 8) {
                score = random.nextInt(80,91);
                scores.set(i,score);
            }
            if (number == 9 || number == 10) {
                score = random.nextInt(90,101);
                scores.set(i,score);
            }
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append(", scores=").append(scores);
        sb.append('}');
        return sb.toString();
    }
}
