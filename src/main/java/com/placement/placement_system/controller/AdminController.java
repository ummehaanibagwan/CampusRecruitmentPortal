package com.placement.placement_system.controller;

import com.placement.placement_system.model.Admin;
import com.placement.placement_system.model.Student;
import com.placement.placement_system.model.Company;
import com.placement.placement_system.model.Drive;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // -------------------- Admin Login --------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        try {
            Admin admin = adminService.login(email, password); // ✅ Use DB login
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Admin login successful",
                    "admin", Map.of(
                            "id", admin.getId(),
                            "email", admin.getEmail(),
                            "name", admin.getName(),
                            "role", "admin"
                    )
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Invalid admin credentials"
            ));
        }
    }

    // -------------------- Dashboard Stats --------------------
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        Map<String, Object> stats = adminService.getDashboardStats();
        return ResponseEntity.ok(stats);
    }

    // -------------------- CRUD Endpoints --------------------
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(adminService.getAllStudents());
    }

    @GetMapping("/companies")
    public ResponseEntity<List<Company>> getAllCompanies() {
        return ResponseEntity.ok(adminService.getAllCompanies());
    }

    @GetMapping("/drives")
    public ResponseEntity<List<Drive>> getAllDrives() {
        return ResponseEntity.ok(adminService.getAllDrives());
    }

    @GetMapping("/applications")
    public ResponseEntity<List<Application>> getAllApplications() {
        return ResponseEntity.ok(adminService.getAllApplications());
    }

    // -------------------- Update Student Placement --------------------
    @PutMapping("/students/{studentId}/placement")
    public ResponseEntity<?> updateStudentPlacement(
            @PathVariable Long studentId,
            @RequestBody Map<String, Double> placementData) {
        try {
            Double packageAmount = placementData.get("packageAmount");
            if (packageAmount == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "success", false,
                        "message", "Package amount is required"
                ));
            }

            adminService.updateStudentPlacementStatus(studentId, packageAmount);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Student placement status updated successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }
}
