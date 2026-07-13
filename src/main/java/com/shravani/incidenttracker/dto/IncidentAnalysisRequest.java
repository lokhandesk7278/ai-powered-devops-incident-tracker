package com.shravani.incidenttracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class IncidentAnalysisRequest {

    @NotBlank(message = "Description is required")
    private String description;

}