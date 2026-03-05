package com.raowahaj.devtrack.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class JobApplication {

    private Long id;

    @NotBlank
    @Size(max=100)
    private String company;

    @NotBlank
    @Size(max=100)
    private String role;

    @NotBlank
    private String location;

    private ApplicationStatus status = ApplicationStatus.APPLIED;

    @NotBlank
    private String appliedDate;

    private String salary;

    private String notes;

    public JobApplication(Long id, String company, String role, String location, ApplicationStatus status, String appliedDate, String salary, String notes) {
        this.id = id;
        this.company = company;
        this.role = role;
        this.location = location;
        this.status = status;
        this.appliedDate = appliedDate;
        this.salary = salary;
        this.notes = notes;
    }

    public JobApplication() {
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public String getLocation() {
        return location;
    }

    public String getAppliedDate() {
        return appliedDate;
    }

    public String getSalary() {
        return salary;
    }

    public String getNotes() {
        return notes;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setAppliedDate(String appliedDate) {
        this.appliedDate = appliedDate;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
