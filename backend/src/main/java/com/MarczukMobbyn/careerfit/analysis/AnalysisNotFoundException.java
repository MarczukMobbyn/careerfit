package com.MarczukMobbyn.careerfit.analysis;

import java.util.UUID;

public class AnalysisNotFoundException extends RuntimeException {
    public AnalysisNotFoundException(UUID id) {
        super("Nie znaleziono analizy o ID: " + id);
    }
}
