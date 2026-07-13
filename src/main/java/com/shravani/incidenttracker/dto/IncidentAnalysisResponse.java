package com.shravani.incidenttracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IncidentAnalysisResponse {

    private String category;

    private String severity;

    private int confidence;

    private String suggestion;

}