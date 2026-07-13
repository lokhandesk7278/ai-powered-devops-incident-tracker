package com.shravani.incidenttracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private long totalIncidents;
    private long open;
    private long resolved;
    private long critical;

}