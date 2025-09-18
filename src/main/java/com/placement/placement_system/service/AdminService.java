package com.placement.placement_system.service;

import com.placement.placement_system.model.*;
import com.placement.placement_system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private DriveRepository driveRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private AdminRepository adminRepository; // ✅ Add AdminRepository

    // -------------------- Admin Login --------------------
    public Admin login(String email, String password) {
        return adminRepository.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }

    // -------------------- Dashboard Stats --------------------
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalStudents = studentRepository.count();
        long placedStudents = studentRepository.countByIsPlacedTrue();

        stats.put("totalStudents", totalStudents);
        stats.put("totalCompanies", companyRepository.count());
        stats.put("totalDrives", driveRepository.count());
        stats.put("placedStudents", placedStudents);
        stats.put("unplacedStudents", totalStudents - placedStudents);

        Double maxPackage = driveRepository.findMaxPackage();
        Double avgPackage = driveRepository.findAvgPackage();
        stats.put("highestPackage", maxPackage != null ? maxPackage : 0.0);
        stats.put("averagePackage", avgPackage != null ? avgPackage : 0.0);

        double placementRate = totalStudents > 0 ? (placedStudents * 100.0) / totalStudents : 0;
        stats.put("placementRate", Math.round(placementRate * 100.0) / 100.0);

        return stats;
    }

    // -------------------- CRUD Methods --------------------
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public List<Drive> getAllDrives() {
        return driveRepository.findAll();
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // -------------------- Update Student Placement --------------------
    public void updateStudentPlacementStatus(Long studentId, Double packageAmount) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setIsPlaced(false);
        student.setPlacedPackage(packageAmount);
        studentRepository.save(student);
    }
}
