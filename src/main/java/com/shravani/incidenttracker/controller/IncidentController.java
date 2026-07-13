package com.shravani.incidenttracker.controller;

import com.shravani.incidenttracker.dto.DashboardResponse;
import com.shravani.incidenttracker.dto.IncidentRequest;
import com.shravani.incidenttracker.entity.Incident;
import com.shravani.incidenttracker.enums.Status;
import com.shravani.incidenttracker.service.IncidentService;
import com.shravani.incidenttracker.enums.Severity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import com.shravani.incidenttracker.dto.IncidentAnalysisRequest;
import com.shravani.incidenttracker.dto.IncidentAnalysisResponse;
import com.shravani.incidenttracker.service.AIAnalysisService;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class IncidentController {

    private final IncidentService service;
    private final AIAnalysisService aiService;

    public IncidentController(
            IncidentService service,
            AIAnalysisService aiService) {

        this.service = service;
        this.aiService = aiService;
    }

    // Create Incident
    @PostMapping("/incidents")
    public Incident createIncident(@Valid @RequestBody IncidentRequest request) {
        return service.createIncident(request);
    }

    // Get All Incidents
    @GetMapping("/incidents")
    public List<Incident> getAllIncidents() {
        return service.getAllIncidents();
    }

    // Get Incident By ID
    @GetMapping("/incidents/{id}")
    public Incident getIncident(@PathVariable Long id) {
        return service.getIncident(id);
    }

    // Delete Incident
    @DeleteMapping("/incidents/{id}")
    public String deleteIncident(@PathVariable Long id) {

        service.deleteIncident(id);

        return "Incident Deleted Successfully";
    }

    // Update Status
    @PatchMapping("/incidents/{id}/status")
    public Incident updateStatus(
            @PathVariable Long id,
            @RequestParam Status status) {

        return service.updateStatus(id, status);
    }

    // Dashboard
    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {

        return service.dashboard();
    }

    @GetMapping("/incidents/search")
    public List<Incident> searchIncident(
            @RequestParam String serviceName){

        return service.searchByService(serviceName);
    }
    @GetMapping("/incidents/filter")
    public List<Incident> filterBySeverity(
            @RequestParam Severity severity){

        return service.filterBySeverity(severity);

    }
    @GetMapping("/incidents/page")
    public Page<Incident> getIncidents(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size){

        return service.getIncidents(page, size);

    }
    @PostMapping("/incidents/analyze")
    public IncidentAnalysisResponse analyzeIncident(
            @Valid @RequestBody IncidentAnalysisRequest request){

        return aiService.analyze(request.getDescription());

    }
}