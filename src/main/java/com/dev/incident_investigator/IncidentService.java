package com.dev.incident_investigator;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public Incident saveIncident(Incident incident) {
        return incidentRepository.save(incident);
    }
    public List<Incident> getAllIncidents() {
    return incidentRepository.findAll();
    }
    public Optional<Incident> getIncidentById(Long id) {
    return incidentRepository.findById(id);
}
public boolean deleteIncident(Long id) {

    if (incidentRepository.existsById(id)) {
        incidentRepository.deleteById(id);
        return true;
    }

    return false;
}
public Optional<Incident> updateIncident(Long id, Incident updatedIncident) {

    Optional<Incident> existingIncident = incidentRepository.findById(id);

    if (existingIncident.isPresent()) {

        Incident incident = existingIncident.get();

        incident.setRepo(updatedIncident.getRepo());
        incident.setFilePath(updatedIncident.getFilePath());
        incident.setErrorLog(updatedIncident.getErrorLog());
        incident.setAiExplanation(updatedIncident.getAiExplanation());

        return Optional.of(incidentRepository.save(incident));
    }

    return Optional.empty();
}

}
