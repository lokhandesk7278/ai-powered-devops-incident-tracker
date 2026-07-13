package com.shravani.incidenttracker.service;

import com.shravani.incidenttracker.dto.DashboardResponse;
import com.shravani.incidenttracker.dto.IncidentRequest;
import com.shravani.incidenttracker.entity.Incident;
import com.shravani.incidenttracker.enums.Severity;
import com.shravani.incidenttracker.enums.Status;
import com.shravani.incidenttracker.exception.ResourceNotFoundException;
import com.shravani.incidenttracker.repository.IncidentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository) {
        this.repository = repository;
    }

    // Create Incident
    public Incident createIncident(IncidentRequest request) {

        Incident incident = Incident.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .severity(request.getSeverity())
                .serviceName(request.getServiceName())
                .status(Status.OPEN)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return repository.save(incident);
    }

    // Get All
    public List<Incident> getAllIncidents() {
        return repository.findAll();
    }

    // Get By Id
    public Incident getIncident(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Incident not found"));
    }

    // Delete
    public void deleteIncident(Long id) {

        Incident incident = getIncident(id);

        repository.delete(incident);
    }

    // Update Status
    public Incident updateStatus(Long id, Status status) {

        Incident incident = getIncident(id);

        incident.setStatus(status);
        incident.setUpdatedAt(LocalDateTime.now());

        return repository.save(incident);
    }

    // Dashboard
    public DashboardResponse dashboard() {

        long total = repository.count();

        long open = repository.findByStatus(Status.OPEN).size();

        long resolved = repository.findByStatus(Status.RESOLVED).size();

        long critical = repository.findBySeverity(Severity.CRITICAL).size();

        return new DashboardResponse(
                total,
                open,
                resolved,
                critical
        );
    }
    public List<Incident> searchByService(String service){

        return repository.findByServiceNameContainingIgnoreCase(service);

    }
    public List<Incident> filterBySeverity(Severity severity) {

        return repository.findBySeverity(severity);

    }
    public Page<Incident> getIncidents(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable);

    }

}