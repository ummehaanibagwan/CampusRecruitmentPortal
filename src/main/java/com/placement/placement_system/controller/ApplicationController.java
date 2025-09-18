package com.placement.placement_system.controller;

import com.placement.placement_system.dto.ApplicationResponseDto;
import com.placement.placement_system.dto.ApplicationWithStudentDTO;
import com.placement.placement_system.dto.StatusUpdateRequest;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.model.Student;
import com.placement.placement_system.service.ApplicationService;
import com.placement.placement_system.repository.ApplicationRepository;
import com.placement.placement_system.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    // Get all applications (simple format for metrics)
    @GetMapping
    public ResponseEntity<List<Application>> getAllApplications() {
        try {
            List<Application> applications = applicationRepository.findAll();
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Get applications with detailed student info for admin dashboard
    @GetMapping("/with-students")
    public ResponseEntity<List<ApplicationWithStudentDTO>> getApplicationsWithStudents() {
        try {
            return ResponseEntity.ok(applicationService.getApplicationsWithStudents());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Get applications with response DTO (if needed for detailed view)
    @GetMapping("/detailed")
    public ResponseEntity<List<ApplicationResponseDto>> getAllApplicationsDetailed() {
        try {
            return ResponseEntity.ok(applicationService.getAllApplications());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Create new application
    @PostMapping
    public ResponseEntity<Application> createApplication(@RequestBody Application application) {
        try {
            // Set default values
            application.setAppliedAt(LocalDateTime.now());
            if (application.getStatus() == null) {
                application.setStatus(Application.ApplicationStatus.APPLIED);
            }

            // Save application
            Application savedApplication = applicationRepository.save(application);
            return ResponseEntity.ok(savedApplication);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Get applications by student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Application>> getApplicationsByStudent(@PathVariable Long studentId) {
        try {
            List<Application> applications = applicationService.getApplicationsByStudent(studentId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Updated: Handle status update with Student.isPlaced sync
    @PutMapping("/{id}/status")
    @Transactional
    public ResponseEntity<Application> updateApplicationStatus(@PathVariable Long id,
                                                               @RequestBody StatusUpdateRequest request) {
        try {
            // Find the application
            Application application = applicationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Application not found"));

            // Update application status
            Application.ApplicationStatus newStatus = Application.ApplicationStatus.valueOf(request.getStatus().toUpperCase());
            application.setStatus(newStatus);
            Application updatedApplication = applicationRepository.save(application);

            // Update student's isPlaced field
            updateStudentPlacementStatus(application.getStudentId());

            return ResponseEntity.ok(updatedApplication);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Helper method to update student placement status
    private void updateStudentPlacementStatus(Long studentId) {
        try {
            // Count selected applications for this student
            long selectedCount = applicationRepository.countByStudentIdAndStatus(studentId, Application.ApplicationStatus.SELECTED);

            // Update student's isPlaced field
            Student student = studentRepository.findById(studentId).orElse(null);
            if (student != null) {
                student.setIsPlaced(selectedCount > 0); // directly use Boolean
                studentRepository.save(student);
            }
        } catch (Exception e) {
            System.err.println("Error updating student placement status: " + e.getMessage());
        }
    }


    // Get applications by drive ID
    @GetMapping("/drive/{driveId}")
    public ResponseEntity<List<Application>> getApplicationsByDrive(@PathVariable Long driveId) {
        try {
            List<Application> applications = applicationService.getApplicationsByDrive(driveId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Updated: Get application statistics with 3-status system
    @GetMapping("/statistics")
    public ResponseEntity<Object> getApplicationStatistics() {
        try {
            List<Application> allApplications = applicationRepository.findAll();

            long totalApplications = allApplications.size();
            long selectedApplications = allApplications.stream()
                    .filter(app -> app.getStatus() == Application.ApplicationStatus.SELECTED)
                    .count();
            long rejectedApplications = allApplications.stream()
                    .filter(app -> app.getStatus() == Application.ApplicationStatus.REJECTED)
                    .count();
            long appliedApplications = allApplications.stream()
                    .filter(app -> app.getStatus() == Application.ApplicationStatus.APPLIED)
                    .count();

            return ResponseEntity.ok(new Object() {
                public final long total = totalApplications;
                public final long selected = selectedApplications;
                public final long rejected = rejectedApplications;
                public final long applied = appliedApplications;
                public final double selectionRate = totalApplications > 0 ?
                        (double) selectedApplications / totalApplications * 100 : 0;
            });
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}