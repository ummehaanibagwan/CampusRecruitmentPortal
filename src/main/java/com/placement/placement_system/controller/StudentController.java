package com.placement.placement_system.controller;

import com.placement.placement_system.model.Student;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.model.Drive;
import com.placement.placement_system.service.StudentService;
import com.placement.placement_system.repository.DriveRepository;
import com.placement.placement_system.repository.ApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private DriveRepository driveRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    // Register
    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return studentService.registerStudent(student);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<Student> login(@RequestParam String email, @RequestParam String password) {
        try {
            Student student = studentService.login(email, password);
            return ResponseEntity.ok(student);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(null); // Unauthorized
        }
    }

    // Upload Resume
    @PostMapping("/{id}/upload-resume")
    public ResponseEntity<String> uploadResume(@PathVariable Long id,
                                               @RequestParam("file") MultipartFile file) throws IOException {
        studentService.uploadResume(id, file);
        return ResponseEntity.ok("Resume uploaded successfully");
    }

    // Download Resume
    @GetMapping("/{id}/resume")
    public ResponseEntity<byte[]> downloadResume(@PathVariable Long id) throws IOException {
        byte[] pdf = studentService.getResume(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Update student by ID
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // Delete student by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // ✅ Get active drives
    @GetMapping("/drives/active")
    public List<Drive> getActiveDrives() {
        return driveRepository.findByIsActiveTrue();
    }

    // ✅ Apply to a drive (Duplicate - should be in ApplicationController)
    @PostMapping("/applications")
    public ResponseEntity<Application> applyToDrive(@RequestBody Application request) {
        request.setAppliedAt(LocalDateTime.now());
        request.setStatus(Application.ApplicationStatus.APPLIED);
        return ResponseEntity.ok(applicationRepository.save(request));
    }

    // ✅ Get student applications (Duplicate - should be in ApplicationController)
    @GetMapping("/applications/{studentId}")
    public List<Application> getStudentApplications(@PathVariable Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    // Remove this duplicate method - it's now properly implemented in ApplicationController
    /*
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Application>> getApplicationsByStudent(@PathVariable Long studentId) {
        List<Application> applications = applicationRepository.findByStudentId(studentId);
        return ResponseEntity.ok(applications);
    }
    */
}