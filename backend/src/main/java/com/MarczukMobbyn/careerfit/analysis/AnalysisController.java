package com.MarczukMobbyn.careerfit.analysis;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    private final AnalysisService analysisService;
    private final AnalysisWorkFlowService analysisWorkFlowService;

    public AnalysisController(AnalysisService analysisService, AnalysisWorkFlowService analysisWorkFlowService) {
        this.analysisService = analysisService;
        this.analysisWorkFlowService = analysisWorkFlowService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnalysisResponse create(@Valid @RequestBody CreateAnalysisRequest request) {
        return analysisWorkFlowService.create(request);
    }

    @GetMapping("/{id}")
    public AnalysisDetailsResponse findById(@PathVariable UUID id) {
        return analysisService.findById(id);
    }

    @GetMapping
    public AnalysisPageResponse findAll(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be greater or equal to 0 and size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending().and(Sort.by("id").descending()));

        Page<AnalysisResponse> result = analysisService.findAll(pageable);

        return new AnalysisPageResponse(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        analysisService.deleteById(id);
    }
}

