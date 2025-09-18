package com.placement.placement_system.service;

import com.placement.placement_system.model.Company;
import com.placement.placement_system.model.Drive;
import com.placement.placement_system.model.Application;
import com.placement.placement_system.model.Student;
import com.placement.placement_system.repository.CompanyRepository;
import com.placement.placement_system.repository.DriveRepository;
import com.placement.placement_system.repository.ApplicationRepository;
import com.placement.placement_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private DriveRepository driveRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // ------------------ Existing Methods ------------------

    // Register a new company
    public Company registerCompany(Company company) {
        if (companyRepository.existsByEmail(company.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        company.setPassword(passwordEncoder.encode(company.getPassword()));
        return companyRepository.save(company);
    }

    // Login company
    public Company loginCompany(String email, String password) {
        Optional<Company> companyOpt = companyRepository.findByEmail(email);
        if (companyOpt.isPresent() && passwordEncoder.matches(password, companyOpt.get().getPassword())) {
            return companyOpt.get();
        }
        throw new RuntimeException("Invalid email or password");
    }

    // Post a new drive
    public Drive postDrive(Long companyId, Drive drive) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        drive.setCompanyId(company.getId());

        drive.setIsActive(true);
        return driveRepository.save(drive);
    }

    // Get all drives posted by the company
    public List<Drive> getCompanyDrives(Long companyId) {
        return driveRepository.findByCompanyIdOrderByCreatedAtDesc(companyId);
    }

    // Get all applications for a specific drive
    public List<Application> getDriveApplications(Long driveId) {
        return applicationRepository.findByDriveIdOrderByAppliedAtDesc(driveId);
    }

    // Update application status
    public void updateApplicationStatus(Long applicationId, Application.ApplicationStatus status) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        applicationRepository.save(application);

        // Update student's placement status when application is updated
        updateStudentPlacementStatus(applicationId);
    }

    // ------------------ NEW CRUD Methods ------------------

    // Get all companies
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    // Get company by ID
    public Company getCompanyById(Long companyId) {
        return companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
    }

    // Update company details
    public Company updateCompany(Long companyId, Company updatedCompany) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.setName(updatedCompany.getName());
        company.setEmail(updatedCompany.getEmail());

        if (updatedCompany.getPassword() != null && !updatedCompany.getPassword().isEmpty()) {
            company.setPassword(passwordEncoder.encode(updatedCompany.getPassword()));
        }

        company.setDescription(updatedCompany.getDescription());

        return companyRepository.save(company);
    }

    // Delete company
    public void deleteCompany(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        companyRepository.delete(company);
    }

    // ------------------ NEW Method: Update Student Placement Status ------------------
    @Transactional
    public void updateStudentPlacementStatus(Long applicationId) {
        Optional<Application> optionalApplication = applicationRepository.findById(applicationId);
        if (optionalApplication.isEmpty()) return;

        Application application = optionalApplication.get();
        Student student = studentRepository.findById(application.getStudentId()).orElse(null);

        if (student != null) {
            if (application.getStatus() == Application.ApplicationStatus.SELECTED) {
                student.setIsPlaced(true);

                if (application.getDrive() != null) {
                    student.setPlacedCompany(application.getDrive().getCompanyId() != null ?
                            driveRepository.findById(application.getDrive().getId())
                                    .map(d -> d.getCompanyId().toString()).orElse(null)
                            : null);
                    student.setPlacedPackage(application.getDrive().getPackageAmount());
                }
            } else {
                student.setIsPlaced(false);
                student.setPlacedCompany(null);
                student.setPlacedPackage(null);
            }

            studentRepository.save(student);
        }
    }
}
