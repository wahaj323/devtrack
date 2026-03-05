package com.raowahaj.devtrack.controller;

import com.raowahaj.devtrack.model.ApiResponse;
import com.raowahaj.devtrack.model.ApplicationStatus;
import com.raowahaj.devtrack.model.JobApplication;
import com.raowahaj.devtrack.service.JobApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
@Validated
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    // GET /api/applications
    // GET /api/applications?status=INTERVIEW
    // GET /api/applications?company=Google
    // GET /api/applications?status=INTERVIEW&company=Google
    @GetMapping
    public ResponseEntity<ApiResponse<List<JobApplication>>> getAll(
            @RequestParam(required = false) ApplicationStatus status,
            @RequestParam(required = false) String company) {

        List<JobApplication> result = service.getAll(status, company);
        return ResponseEntity.ok(new ApiResponse<>(true, result.size() + " application(s) found", result));
    }

    // GET /api/applications/stats
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getStats() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Application stats", service.getStats()));
    }

    // GET /api/applications/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JobApplication>> getById(
            @PathVariable @Positive(message = "ID must be a positive number") Long id) {

        return ResponseEntity.ok(new ApiResponse<>(true, "Application found", service.getById(id)));
    }

    // POST /api/applications
    @PostMapping
    public ResponseEntity<ApiResponse<JobApplication>> create(
            @Valid @RequestBody JobApplication application) {

        JobApplication created = service.create(application);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location)
                .body(new ApiResponse<>(true, "Application created", created));
    }

    // PUT /api/applications/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<JobApplication>> update(
            @PathVariable @Positive Long id,
            @Valid @RequestBody JobApplication application) {

        return ResponseEntity.ok(new ApiResponse<>(true, "Application updated", service.update(id, application)));
    }

    // PATCH /api/applications/{id}/status
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<JobApplication>> patchStatus(
            @PathVariable @Positive Long id,
            @RequestBody Map<String, String> body) {

        // Read "status" from the JSON body: { "status": "INTERVIEW" }
        ApplicationStatus newStatus = ApplicationStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(new ApiResponse<>(true, "Status updated", service.patchStatus(id, newStatus)));
    }

    // DELETE /api/applications/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive Long id) {

        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}