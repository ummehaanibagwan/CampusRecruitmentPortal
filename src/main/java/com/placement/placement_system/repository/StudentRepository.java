package com.placement.placement_system.repository;

import com.placement.placement_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Find student by roll number
    Optional<Student> findByRollNumber(String rollNumber);

    // Find students by department
    List<Student> findByDepartment(String department);

    // Find students by placement status
    List<Student> findByIsPlaced(Boolean isPlaced);

    // Count students by placement status - THIS IS THE MISSING METHOD
    long countByIsPlacedTrue();

    // Alternative way to count placed students using @Query annotation
    @Query("SELECT COUNT(s) FROM Student s WHERE s.isPlaced = true")
    long countPlacedStudents();

    // Count unplaced students
    long countByIsPlacedFalse();

    // Find students with CGPA greater than specified value
    List<Student> findByCgpaGreaterThanEqual(Double cgpa);

    // Find students by department and placement status
    List<Student> findByDepartmentAndIsPlaced(String department, Boolean isPlaced);

    // Find placed students with package greater than specified amount
    @Query("SELECT s FROM Student s WHERE s.isPlaced = true AND s.placedPackage >= ?1")
    List<Student> findPlacedStudentsWithPackageGreaterThan(Double packageAmount);

    // Get all placed students ordered by package in descending order
    @Query("SELECT s FROM Student s WHERE s.isPlaced = true ORDER BY s.placedPackage DESC")
    List<Student> findPlacedStudentsOrderByPackageDesc();

    // Check if student exists by email
    boolean existsByEmail(String email);

    // Check if student exists by roll number
    boolean existsByRollNumber(String rollNumber);
}