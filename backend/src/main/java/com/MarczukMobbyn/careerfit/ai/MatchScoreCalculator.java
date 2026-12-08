package com.MarczukMobbyn.careerfit.ai;

import org.springframework.stereotype.Component;

@Component
public class MatchScoreCalculator {

    public Integer calculate(AiAnalysisResult result) {
        int earnedPoints = 0;
        int possiblePoints = 0;

        for (var requirement : result.requirements()) {
            int weight = requirement.required() ? 2 : 1;

            possiblePoints += weight;

            if (requirement.status() == AiAnalysisResult.MatchStatus.MATCHED) {
                earnedPoints += weight;
            }
        }

        if (possiblePoints == 0) {
            return null;
        }

        return (int) Math.round(
                100.0 * earnedPoints / possiblePoints
        );
    }
}