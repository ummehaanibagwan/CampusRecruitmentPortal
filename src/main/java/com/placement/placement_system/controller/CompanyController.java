package com.placement.placement_system.controller;

import com.placement.placement_system.model.Company;
import com.placement.placement_system.model.Drive;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("/register")
    public ResponseEntity<?> registerCompany(@RequestBody Company company) {
        try {
            Company registeredCompany = companyService.registerCompany(company);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Company registered successfully",
                    "company", registeredCompany
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginCompany(@RequestBody Map<String, String> credentials) {
        try {
            String email = credentials.get("email");
            String password = credentials.get("password");

            Company company = companyService.loginCompany(email, password);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Login successful",
                    "company", company
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @PostMapping("/{companyId}/drives")
    public ResponseEntity<?> postDrive(@PathVariable Long companyId, @RequestBody Drive drive) {
        try {
            Drive postedDrive = companyService.postDrive(companyId, drive);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Drive posted successfully",
                    "drive", postedDrive
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @GetMapping("/{companyId}/drives")
    public ResponseEntity<List<Drive>> getCompanyDrives(@PathVariable Long companyId) {
        List<Drive> drives = companyService.getCompanyDrives(companyId);
        return ResponseEntity.ok(drives);
    }

    @GetMapping("/drives/{driveId}/applications")
    public ResponseEntity<List<Application>> getDriveApplications(@PathVariable Long driveId) {
        List<Application> applications = companyService.getDriveApplications(driveId);
        return ResponseEntity.ok(applications);
    }

    // ✅ Updated endpoint: update application status AND student placement
    @PutMapping("/applications/{applicationId}/status")
    @Transactional
    public ResponseEntity<?> updateApplicationStatus(
            @PathVariable Long applicationId,
            @RequestBody Map<String, String> statusUpdate) {
        try {
            String statusStr = statusUpdate.get("status");
            Application.ApplicationStatus status = Application.ApplicationStatus.valueOf(statusStr.toUpperCase());

            // Update application status
            companyService.updateApplicationStatus(applicationId, status);

            // ✅ Update student placement if status is SELECTED
            companyService.updateStudentPlacementStatus(applicationId);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Application status updated successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    // ✅ New endpoint: get all companies
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }
}
