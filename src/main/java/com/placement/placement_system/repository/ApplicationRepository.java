package com.placement.placement_system.repository;

import com.placement.placement_system.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // ✅ Check if a student has already applied to a drive
    boolean existsByStudentIdAndDriveId(Long studentId, Long driveId);

    // ✅ Get all applications for a given drive (latest first)
    List<Application> findByDriveIdOrderByAppliedAtDesc(Long driveId);

    // ✅ Simple version without sorting
    List<Application> findByDriveId(Long driveId);

    // ✅ Get all applications for a student (latest first)
    List<Application> findByStudentIdOrderByAppliedAtDesc(Long studentId);

    // ✅ Simple version if you don't need sorting
    List<Application> findByStudentId(Long studentId);

    // 🆕 Count applications by student ID and status (for placement tracking)
    long countByStudentIdAndStatus(Long studentId, Application.ApplicationStatus status);

    // 🆕 Find applications by student ID and status
    List<Application> findByStudentIdAndStatus(Long studentId, Application.ApplicationStatus status);

    // 🆕 Count applications by status (for statistics)
    long countByStatus(Application.ApplicationStatus status);

    // 🆕 Get department-wise application statistics
    @Query("SELECT s.department, COUNT(a), " +
            "SUM(CASE WHEN a.status = :selectedStatus THEN 1 ELSE 0 END) " +
            "FROM Application a JOIN Student s ON a.studentId = s.id " +
            "GROUP BY s.department")
    List<Object[]> findApplicationStatsByDepartment(@Param("selectedStatus") Application.ApplicationStatus selectedStatus);

    // 🆕 Get company-wise application statistics
    @Query("SELECT c.name, COUNT(a), " +
            "SUM(CASE WHEN a.status = :selectedStatus THEN 1 ELSE 0 END) " +
            "FROM Application a " +
            "JOIN Drive d ON a.driveId = d.id " +
            "JOIN Company c ON d.companyId = c.id " +
            "GROUP BY c.name")
    List<Object[]> findApplicationStatsByCompany(@Param("selectedStatus") Application.ApplicationStatus selectedStatus);

    // 🆕 Count total applications for a company
    @Query("SELECT COUNT(a) FROM Application a " +
            "JOIN Drive d ON a.driveId = d.id " +
            "WHERE d.companyId = :companyId")
    long countApplicationsByCompanyId(@Param("companyId") Long companyId);

    // 🆕 Count selected applications for a company
    @Query("SELECT COUNT(a) FROM Application a " +
            "JOIN Drive d ON a.driveId = d.id " +
            "WHERE d.companyId = :companyId AND a.status = :status")
    long countApplicationsByCompanyIdAndStatus(@Param("companyId") Long companyId,
                                               @Param("status") Application.ApplicationStatus status);

    @Query(value = "SELECT a.id, a.student_id, s.name, s.email, " +
            "a.drive_id, d.title, d.job_role, c.name, " +
            "d.package_amount, a.status, a.applied_at " +
            "FROM applications a " +
            "JOIN students s ON a.student_id = s.id " +
            "JOIN drives d ON a.drive_id = d.id " +
            "JOIN companies c ON d.company_id = c.id",
            nativeQuery = true)
    List<Object[]> findAllWithStudentsAndDrives();

}