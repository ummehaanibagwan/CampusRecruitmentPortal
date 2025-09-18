package com.placement.placement_system.repository;

import com.placement.placement_system.model.Drive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface DriveRepository extends JpaRepository<Drive, Long> {

    // Find drives by company ID
    List<Drive> findByCompanyId(Long companyId);

    // Find drives by date
    List<Drive> findByDriveDate(LocalDate driveDate);

    // Find upcoming drives
    List<Drive> findByDriveDateAfter(LocalDate date);

    // Find past drives
    List<Drive> findByDriveDateBefore(LocalDate date);

    // Find drives by package range
    List<Drive> findByPackageAmountBetween(Double minPackage, Double maxPackage);

    // Find drives by minimum CGPA requirement
    List<Drive> findByMinCgpaLessThanEqual(Double cgpa);

    // THESE ARE THE MISSING METHODS FOR PACKAGE STATISTICS
    @Query("SELECT MAX(d.packageAmount) FROM Drive d")
    Double findMaxPackage();

    @Query("SELECT AVG(d.packageAmount) FROM Drive d")
    Double findAvgPackage();

    @Query("SELECT MIN(d.packageAmount) FROM Drive d")
    Double findMinPackage();

    // Find drives with package greater than specified amount
    @Query("SELECT d FROM Drive d WHERE d.packageAmount >= ?1")
    List<Drive> findDrivesWithPackageGreaterThan(Double packageAmount);

    // Find active drives (assuming you have an 'active' field)
    List<Drive> findByIsActiveTrue();

    // Get drives ordered by package amount descending
    List<Drive> findAllByOrderByPackageAmountDesc();

    // Get drives ordered by date ascending
    List<Drive> findAllByOrderByDriveDateAsc();

    // Count drives by company
    long countByCompanyId(Long companyId);

    // Find drives by eligibility criteria
    @Query("SELECT d FROM Drive d WHERE d.minCgpa <= ?1 AND d.packageAmount >= ?2")
    List<Drive> findEligibleDrives(Double studentCgpa, Double minPackage);

    // Find drives by company ID ordered by created date descending
    List<Drive> findByCompanyIdOrderByCreatedAtDesc(Long companyId);

    // Alternative method if you don't have createdAt field
    List<Drive> findByCompanyIdOrderByIdDesc(Long companyId);
}