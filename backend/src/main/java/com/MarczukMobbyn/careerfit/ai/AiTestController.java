package com.MarczukMobbyn.careerfit.ai;

import com.MarczukMobbyn.careerfit.analysis.CreateAnalysisRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiTestController {

    private final AiService aiService;

    public AiTestController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/test")
    public AiTestResponse testConnection() {
        String response = aiService.testConnection();
        return new AiTestResponse(response);
    }

    @PostMapping("/analyze")
    public AnalysisReportResponse analyze(
            @Valid @RequestBody CreateAnalysisRequest request
    ) {
        return aiService.analyze(
                request.cvText(),
                request.jobOfferText()
        );
    }

    public record AiTestResponse(String response) {}
}
