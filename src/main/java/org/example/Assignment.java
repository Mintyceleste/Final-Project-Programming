package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores = new ArrayList<>();
    private static int nextId;

    private double calcAssignmentAvg() {
        double sum = 0;
        for (int i = 0; i < scores.size(); i++) {
          sum += scores.get(i);
        }

        return sum / scores.size();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append(", scores=").append(scores);
        sb.append(", assignmentId=").append(assignmentId);
        sb.append(", assignmentName=").append(assignmentName);
        sb.append('}');
        return sb.toString();
    }

    private void generateRandomScore() {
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

}
