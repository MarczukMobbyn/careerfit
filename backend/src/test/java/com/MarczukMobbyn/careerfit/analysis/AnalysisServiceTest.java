package com.MarczukMobbyn.careerfit.analysis;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnalysisServiceTest {

    @Mock
    private AnalysisRepository analysisRepository;

    @InjectMocks
    private AnalysisService analysisService;

    @Test
    void shouldDeleteAnalysisWhenItExists() {
        // Arrange
        UUID id = UUID.randomUUID();

        when(analysisRepository.existsById(id))
                .thenReturn(true);

        // Act
        analysisService.deleteById(id);

        // Assert
        verify(analysisRepository).deleteById(id);
    }
}