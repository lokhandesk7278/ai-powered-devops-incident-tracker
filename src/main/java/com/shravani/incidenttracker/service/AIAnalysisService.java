package com.shravani.incidenttracker.service;

import com.shravani.incidenttracker.dto.IncidentAnalysisResponse;
import org.springframework.stereotype.Service;

@Service
public class AIAnalysisService {

    public IncidentAnalysisResponse analyze(String description) {

        String text = description.toLowerCase();

        // Database Issues
        if(text.contains("database") || text.contains("sql")){

            return new IncidentAnalysisResponse(
                    "Database",
                    "HIGH",
                    95,
                    "Check database connectivity and restart the connection pool."
            );
        }

        // Network Issues
        if(text.contains("timeout") || text.contains("network")){

            return new IncidentAnalysisResponse(
                    "Network",
                    "HIGH",
                    90,
                    "Verify API response time and network latency."
            );
        }

        // Payment Issues
        if(text.contains("payment")){

            return new IncidentAnalysisResponse(
                    "Payment",
                    "CRITICAL",
                    97,
                    "Verify payment gateway and downstream services."
            );
        }

        // Memory Issues
        if(text.contains("memory") || text.contains("heap")){

            return new IncidentAnalysisResponse(
                    "Infrastructure",
                    "MEDIUM",
                    88,
                    "Increase heap memory or optimize memory usage."
            );
        }

        // CPU Issues
        if(text.contains("cpu")){

            return new IncidentAnalysisResponse(
                    "Infrastructure",
                    "HIGH",
                    91,
                    "Check CPU utilization and running processes."
            );
        }

        // Disk Issues
        if(text.contains("disk")){

            return new IncidentAnalysisResponse(
                    "Storage",
                    "HIGH",
                    92,
                    "Verify available disk space."
            );
        }

        // Null Pointer
        if(text.contains("nullpointer") || text.contains("null pointer")){

            return new IncidentAnalysisResponse(
                    "Application",
                    "HIGH",
                    94,
                    "Fix NullPointerException in application code."
            );
        }

        // Authentication
        if(text.contains("authentication") || text.contains("login")){

            return new IncidentAnalysisResponse(
                    "Security",
                    "CRITICAL",
                    98,
                    "Verify authentication server and user credentials."
            );
        }

        return new IncidentAnalysisResponse(
                "General",
                "LOW",
                70,
                "Manual investigation required."
        );

    }

}