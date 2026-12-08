package com.MarczukMobbyn.careerfit.ai;

import org.springframework.stereotype.Component;

@Component
public class AiResultValidator {
    public void validate(AiAnalysisResult result, String cvText, String jobOfferText
    ) {
        if (result == null
                || result.requirements() == null
                || result.suggestions() == null) {
            throw new IllegalStateException(
                    "Model zwrócił niekompletny wynik analizy"
            );
        }

        for (var requirement : result.requirements()) {
            if (requirement == null
                    || isBlank(requirement.requirement())
                    || requirement.status() == null
                    || isBlank(requirement.explanation())) {
                throw new IllegalStateException(
                        "Model zwrócił niekompletne wymaganie"
                );
            }

            if (isBlank(requirement.offerEvidence())
                    || !jobOfferText.contains(requirement.offerEvidence())) {
                throw new IllegalStateException(
                        "Cytat wymagania nie występuje w ofercie"
                );
            }

            String evidence = requirement.cvEvidence();

            if (evidence == null) {
                throw new IllegalStateException(
                        "Model nie zwrócił pola cvEvidence"
                );
            }

            if (!evidence.isBlank() && !cvText.contains(evidence)) {
                throw new IllegalStateException(
                        "Cytat nie występuje w CV"
                );
            }

            if (requirement.status() != AiAnalysisResult.MatchStatus.NOT_FOUND
                    && evidence.isBlank()) {
                throw new IllegalStateException(
                        "Ocena MATCHED lub UNCERTAIN wymaga cytatu z CV"
                );
            }
        }

        for (String suggestion : result.suggestions()) {
            if (isBlank(suggestion)) {
                throw new IllegalStateException(
                        "Model zwrócił pustą sugestię"
                );
            }
        }
    }

    private boolean isBlank(String text) {
        return text == null || text.isBlank();
    }
}
