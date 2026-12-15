package com.MarczukMobbyn.careerfit.ai;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatchScoreCalculatorTest {

    private final MatchScoreCalculator matchScoreCalculator = new MatchScoreCalculator();

    @Test
    void shouldReturn100WhenAllRequirementsAreMatched() {
        // arrange
        var java = new AiAnalysisResult.RequirementMatch(
            "Java",
            "Wymagana znajomość Java",
            true,
            AiAnalysisResult.MatchStatus.MATCHED,
            "Znam Java",
            "Potwierdzono znajomość java"
        );

        var result = new AiAnalysisResult(List.of(java), List.of());

        // act
        Optional<Integer> score = matchScoreCalculator.calculate(result);

        // assert
        assertEquals(Optional.of(100), score);
    }

    @Test
    void shouldGiveMoreWeightToRequiredSkills()
    {
        //arrange
        var java = new AiAnalysisResult.RequirementMatch(
                "Java",
                "Wymagana znajomość Java",
                true,
                AiAnalysisResult.MatchStatus.MATCHED,
                "Znam Java",
                "Potwierdzono znajomość java"
        );

        var docker = new AiAnalysisResult.RequirementMatch(
                "Docker",
                "Mile widziana znajomość Docker",
                false,
                AiAnalysisResult.MatchStatus.NOT_FOUND,
                "",
                "Nie znaleziono w cv"
        );

        var result = new AiAnalysisResult(List.of(java, docker), List.of());

        //act
        Optional<Integer> score = matchScoreCalculator.calculate(result);

        //assert
        assertEquals(Optional.of(67), score);
    }

    @Test
    void shouldReturnEmptyWhenThereAreNoRequirements() {
        var result = new AiAnalysisResult(List.of(), List.of());

        //act
        Optional<Integer> score = matchScoreCalculator.calculate(result);

        //assert
        assertEquals(Optional.empty(), score);
    }
}
