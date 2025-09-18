package com.placement.placement_system.service;

import com.placement.placement_system.dto.ApplicationResponseDto;
import com.placement.placement_system.dto.ApplicationWithStudentDTO;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.model.Company;
import com.placement.placement_system.model.Drive;
import com.placement.placement_system.model.Student;
import com.placement.placement_system.repository.ApplicationRepository;
import com.placement.placement_system.repository.CompanyRepository;
import com.placement.placement_system.repository.DriveRepository;
import com.placement.placement_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DriveRepository driveRepository;

    @Autowired
    private CompanyRepository companyRepository;

    // ✅ Return basic ApplicationResponseDto
    public List<ApplicationResponseDto> getAllApplications() {
        return applicationRepository.findAll().stream().map(app -> {
            ApplicationResponseDto dto = new ApplicationResponseDto();
            dto.setId(app.getId());

            Student student = studentRepository.findById(app.getStudentId()).orElse(null);
            Drive drive = driveRepository.findById(app.getDriveId()).orElse(null);

            if (student != null) dto.setStudentName(student.getName());
            if (drive != null) {
                dto.setDriveTitle(drive.getTitle());
                Company company = companyRepository.findById(drive.getCompanyId()).orElse(null);
                if (company != null) {
                    dto.setCompanyName(company.getName());
                }
            }

            dto.setAppliedAt(app.getAppliedAt());
            dto.setStatus(app.getStatus().name());

            return dto;
        }).collect(Collectors.toList());
    }

    // ✅ Return joined Application + Student details with null-safety and isPlaced
    public List<ApplicationWithStudentDTO> getApplicationsWithStudents() {
        return applicationRepository.findAll().stream().map(app -> {
            ApplicationWithStudentDTO dto = new ApplicationWithStudentDTO();
            dto.setId(app.getId());

            Student student = studentRepository.findById(app.getStudentId()).orElse(null);
            Drive drive = driveRepository.findById(app.getDriveId()).orElse(null);

            // Null-safe student mapping
            if (student != null) {
                dto.setStudentName(student.getName() != null ? student.getName() : "N/A");
                dto.setStudentEmail(student.getEmail() != null ? student.getEmail() : "N/A");
                dto.setStudentUsn(student.getRollNumber() != null ? student.getRollNumber() : "N/A");
                dto.setStudentDepartment(student.getDepartment() != null ? student.getDepartment() : "N/A");
                dto.setStudentPhone(student.getPhone() != null ? student.getPhone() : "N/A");
                dto.setStudentCgpa(student.getCgpa() != null ? student.getCgpa() : 0.0);
                dto.setIsPlaced(student.getIsPlaced() != null ? student.getIsPlaced() : false);
            } else {
                dto.setStudentName("N/A");
                dto.setStudentEmail("N/A");
                dto.setStudentUsn("N/A");
                dto.setStudentDepartment("N/A");
                dto.setStudentPhone("N/A");
                dto.setStudentCgpa(0.0);
                dto.setIsPlaced(false);
            }

            // Null-safe drive mapping
            if (drive != null) {
                dto.setJobTitle(drive.getTitle() != null ? drive.getTitle() : "N/A");
                dto.setPackageAmount(drive.getPackageAmount() != null ? drive.getPackageAmount() : 0.0);

                Company company = companyRepository.findById(drive.getCompanyId()).orElse(null);
                dto.setCompanyName(company != null && company.getName() != null ? company.getName() : "N/A");
            } else {
                dto.setJobTitle("N/A");
                dto.setPackageAmount(0.0);
                dto.setCompanyName("N/A");
            }

            dto.setAppliedAt(app.getAppliedAt());
            dto.setStatus(app.getStatus() != null ? app.getStatus().name() : "APPLIED");

            return dto;
        }).collect(Collectors.toList());
    }

    // ✅ Get applications by student ID
    public List<Application> getApplicationsByStudent(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    // ✅ Update application status
    public Application updateApplicationStatus(Long id, Application.ApplicationStatus status) {
        Optional<Application> optionalApplication = applicationRepository.findById(id);

        if (optionalApplication.isEmpty()) {
            throw new RuntimeException("Application not found with id: " + id);
        }

        Application application = optionalApplication.get();
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    // ✅ Get applications by drive ID
    public List<Application> getApplicationsByDrive(Long driveId) {
        return applicationRepository.findByDriveId(driveId);
    }
}
