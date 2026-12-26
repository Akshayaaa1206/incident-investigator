package com.dev.incident_investigator;

import org.springframework.stereotype.Service;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }
    
    public Incident saveIncident(Incident incident) {
        return incidentRepository.save(incident);
    }
}
