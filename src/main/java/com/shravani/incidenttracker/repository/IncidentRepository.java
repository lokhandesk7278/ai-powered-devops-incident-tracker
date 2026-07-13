package com.shravani.incidenttracker.repository;

import com.shravani.incidenttracker.entity.Incident;
import com.shravani.incidenttracker.enums.Severity;
import com.shravani.incidenttracker.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findBySeverity(Severity severity);

    List<Incident> findByStatus(Status status);

    List<Incident> findByServiceName(String serviceName);
    List<Incident> findByServiceNameContainingIgnoreCase(String serviceName);


}