package com.placement.placement_system.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "drives")
public class Drive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(name = "company_id", nullable = false)
    private Long companyId;  // ✅ stays as ID, no relation

    @Column(nullable = false)
    private LocalDate driveDate;

    @Column(nullable = false)
    private Double packageAmount;

    @Column(nullable = false)
    private Double minCgpa;

    @Column
    private String location;

    @Column
    private String requirements;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean isActive = true;

    @Column
    private LocalDate applicationDeadline;

    @Column
    private Integer maxApplications;

    @Column
    private String jobRole;

    @Column
    private String eligibilityCriteria;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    // Default constructor
    public Drive() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor
    public Drive(String title, String description, Long companyId, LocalDate driveDate,
                 Double packageAmount, Double minCgpa) {
        this.title = title;
        this.description = description;
        this.companyId = companyId;
        this.driveDate = driveDate;
        this.packageAmount = packageAmount;
        this.minCgpa = minCgpa;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // JPA callback methods
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public LocalDate getDriveDate() { return driveDate; }
    public void setDriveDate(LocalDate driveDate) { this.driveDate = driveDate; }

    public Double getPackageAmount() { return packageAmount; }
    public void setPackageAmount(Double packageAmount) { this.packageAmount = packageAmount; }

    public Double getMinCgpa() { return minCgpa; }
    public void setMinCgpa(Double minCgpa) { this.minCgpa = minCgpa; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDate getApplicationDeadline() { return applicationDeadline; }
    public void setApplicationDeadline(LocalDate applicationDeadline) { this.applicationDeadline = applicationDeadline; }

    public Integer getMaxApplications() { return maxApplications; }
    public void setMaxApplications(Integer maxApplications) { this.maxApplications = maxApplications; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public String getEligibilityCriteria() { return eligibilityCriteria; }
    public void setEligibilityCriteria(String eligibilityCriteria) { this.eligibilityCriteria = eligibilityCriteria; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Drive{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", companyId=" + companyId +
                ", driveDate=" + driveDate +
                ", packageAmount=" + packageAmount +
                ", minCgpa=" + minCgpa +
                ", location='" + location + '\'' +
                ", requirements='" + requirements + '\'' +
                ", isActive=" + isActive +
                ", applicationDeadline=" + applicationDeadline +
                ", maxApplications=" + maxApplications +
                ", jobRole='" + jobRole + '\'' +
                ", eligibilityCriteria='" + eligibilityCriteria + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
