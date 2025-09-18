package com.placement.placement_system.dto;

import java.time.LocalDateTime;

public class ApplicationResponseDto {
    private Long id;
    private Long studentId;
    private Long driveId;
    private String status;              // ✅ String
    private LocalDateTime appliedAt;

    // Student details
    private String studentName;
    private String studentEmail;

    // Company and Drive details
    private String companyName;
    private String driveTitle;          // ✅ matches service
    private String jobTitle;
    private Double packageAmount;

    // Default constructor
    public ApplicationResponseDto() {}

    // ✅ Existing constructor
    public ApplicationResponseDto(Long id, Long studentId, Long driveId, String status,
                                  LocalDateTime appliedAt) {
        this.id = id;
        this.studentId = studentId;
        this.driveId = driveId;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    // ✅ New constructor for JPQL projection (Application + Student + Drive + Company)
    public ApplicationResponseDto(Long id, Long studentId, String studentName, String studentEmail,
                                  Long driveId, String driveTitle, String jobTitle, String companyName,
                                  Double packageAmount, String status, LocalDateTime appliedAt) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.driveId = driveId;
        this.driveTitle = driveTitle;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.packageAmount = packageAmount;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    // Getters and Setters (unchanged)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getDriveId() { return driveId; }
    public void setDriveId(Long driveId) { this.driveId = driveId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDriveTitle() { return driveTitle; }
    public void setDriveTitle(String driveTitle) { this.driveTitle = driveTitle; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public Double getPackageAmount() { return packageAmount; }
    public void setPackageAmount(Double packageAmount) { this.packageAmount = packageAmount; }
}
