package com.MarczukMobbyn.careerfit.ai;

import java.util.List;

public record AiAnalysisResult(
        List<RequirementMatch> requirements,
        List<String> suggestions
) {

    public record RequirementMatch(
            String requirement, //wymaganie, np „Znajomość Spring Boot”
            String offerEvidence, 	//dosłowny cytat z oferty potwierdzający wymaganie
            boolean required, //czy oferta wskazuje wymaganie jako obowiązkowe
            MatchStatus status, //czy w CV znaleziono potwierdzenie
            String cvEvidence, //dosłowny cytat z CV; pusty tekst, gdy brak dowodu
            String explanation //krótkie uzasadnienie oceny
    ) {}

    public enum MatchStatus {
        MATCHED,
        UNCERTAIN,
        NOT_FOUND
    }
}
