package com.raowahaj.devtrack.service;

import com.raowahaj.devtrack.exception.ApplicationNotFoundException;
import com.raowahaj.devtrack.model.ApplicationStatus;
import com.raowahaj.devtrack.model.JobApplication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class JobApplicationService {

    private List<JobApplication> applications = new ArrayList<>(Arrays.asList(
            new JobApplication(1L, "Google",       "Backend Engineer",   "Remote",  ApplicationStatus.APPLIED,    "2026-03-01", "Not Disclosed", "Applied via LinkedIn"),
            new JobApplication(2L, "Arbisoft",     "Java Developer",     "Lahore",  ApplicationStatus.INTERVIEW,  "2026-03-02", "PKR 150k",      "HR call scheduled"),
            new JobApplication(3L, "Systems Ltd",  "Spring Boot Dev",    "Karachi", ApplicationStatus.REJECTED,   "2026-02-20", "PKR 120k",      "No feedback given"),
            new JobApplication(4L, "10Pearls",     "Full Stack Dev",     "Remote",  ApplicationStatus.OFFER,      "2026-02-25", "PKR 180k",      "Offer received!"),
            new JobApplication(5L, "Folio3",       "Software Engineer",  "Karachi", ApplicationStatus.APPLIED,    "2026-03-03", "Not Disclosed", "Referral from friend"),
            new JobApplication(6L, "NetSol",       "API Developer",      "Lahore",  ApplicationStatus.WITHDRAWN,  "2026-02-18", "PKR 130k",      "Withdrew — low salary")
    ));

    private Long nextId = 7L;

    // ── GET ALL (with optional status filter + company search) ────────────────
    public List<JobApplication> getAll(ApplicationStatus status, String company) {
        return applications.stream()
                .filter(a -> status == null || a.getStatus() == status)
                .filter(a -> company == null || a.getCompany().toLowerCase().contains(company.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ── GET ONE ───────────────────────────────────────────────────────────────
    public JobApplication getById(Long id) {
        return applications.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ApplicationNotFoundException(id));
    }

    // ── GET STATS ─────────────────────────────────────────────────────────────
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", (long) applications.size());
        for (ApplicationStatus s : ApplicationStatus.values()) {
            stats.put(s.name(), applications.stream()
                    .filter(a -> a.getStatus() == s)
                    .count());
        }
        return stats;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────
    public JobApplication create(JobApplication application) {
        if (application.getStatus() == null) {
            application.setStatus(ApplicationStatus.APPLIED);
        }
        application.setId(nextId++);
        applications.add(application);
        return application;
    }

    // ── FULL UPDATE (PUT) ─────────────────────────────────────────────────────
    public JobApplication update(Long id, JobApplication updated) {
        for (int i = 0; i < applications.size(); i++) {
            if (applications.get(i).getId().equals(id)) {
                updated.setId(id);
                applications.set(i, updated);
                return updated;
            }
        }
        throw new ApplicationNotFoundException(id);
    }

    // ── PATCH STATUS ONLY ─────────────────────────────────────────────────────
    public JobApplication patchStatus(Long id, ApplicationStatus newStatus) {
        JobApplication existing = getById(id); // reuses getById — throws 404 if missing
        existing.setStatus(newStatus);
        return existing;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────
    public void delete(Long id) {
        boolean removed = applications.removeIf(a -> a.getId().equals(id));
        if (!removed) throw new ApplicationNotFoundException(id);
    }
}