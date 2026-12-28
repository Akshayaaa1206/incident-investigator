package com.dev.incident_investigator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {
        return incidentService.saveIncident(incident);
    }

    @GetMapping
    public List<Incident> getAllIncidents() {
        return incidentService.getAllIncidents();
    }
    @GetMapping("/{id}")
public ResponseEntity<Incident> getIncidentById(@PathVariable Long id) {

    Optional<Incident> incident = incidentService.getIncidentById(id);

    if (incident.isPresent()) {
        return ResponseEntity.ok(incident.get());
    } else {
        return ResponseEntity.notFound().build();
    }
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteIncident(@PathVariable Long id) {

    boolean deleted = incidentService.deleteIncident(id);

    if (deleted) {
        return ResponseEntity.noContent().build();
    } else {
        return ResponseEntity.notFound().build();
    }
}
@PutMapping("/{id}")
public ResponseEntity<Incident> updateIncident(
        @PathVariable Long id,
        @RequestBody Incident updatedIncident) {

    Optional<Incident> incident =
            incidentService.updateIncident(id, updatedIncident);

    if (incident.isPresent()) {
        return ResponseEntity.ok(incident.get());
    } else {
        return ResponseEntity.notFound().build();
    }
}
}
