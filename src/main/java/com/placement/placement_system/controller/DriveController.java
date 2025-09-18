package com.placement.placement_system.controller;

import com.placement.placement_system.model.Drive;
import com.placement.placement_system.repository.DriveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/drives")
@CrossOrigin(origins = "http://localhost:3000") // adjust frontend port if needed
public class DriveController {

    @Autowired
    private DriveRepository driveRepository;

    // ✅ Get all drives
    @GetMapping
    public List<Drive> getAllDrives() {
        return driveRepository.findAll();
    }

    // ✅ Get drive by ID
    @GetMapping("/{id}")
    public ResponseEntity<Drive> getDriveById(@PathVariable Long id) {
        Optional<Drive> drive = driveRepository.findById(id);
        return drive.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Create drive (auto-fills createdAt & isActive)
    @PostMapping
    public ResponseEntity<Drive> createDrive(@RequestBody Drive drive) {
        drive.setCreatedAt(LocalDateTime.now()); // auto-fill timestamp
        drive.setIsActive(true); // default active
        Drive savedDrive = driveRepository.save(drive);
        return ResponseEntity.ok(savedDrive);
    }

    // ✅ Update drive
    @PutMapping("/{id}")
    public ResponseEntity<Drive> updateDrive(@PathVariable Long id, @RequestBody Drive updatedDrive) {
        return driveRepository.findById(id).map(drive -> {
            drive.setTitle(updatedDrive.getTitle());
            drive.setDescription(updatedDrive.getDescription());
            drive.setLocation(updatedDrive.getLocation());
            drive.setJobRole(updatedDrive.getJobRole()); // corrected
            drive.setPackageAmount(updatedDrive.getPackageAmount());
            drive.setMinCgpa(updatedDrive.getMinCgpa());
            drive.setEligibilityCriteria(updatedDrive.getEligibilityCriteria()); // optional
            drive.setDriveDate(updatedDrive.getDriveDate());
            drive.setApplicationDeadline(updatedDrive.getApplicationDeadline());
            drive.setRequirements(updatedDrive.getRequirements());
            drive.setIsActive(updatedDrive.getIsActive());
            drive.setUpdatedAt(LocalDateTime.now()); // auto-update timestamp
            return ResponseEntity.ok(driveRepository.save(drive));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Delete drive
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDrive(@PathVariable Long id) {
        if (driveRepository.existsById(id)) {
            driveRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
