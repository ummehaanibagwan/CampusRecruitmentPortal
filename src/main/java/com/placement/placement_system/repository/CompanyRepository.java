package com.placement.placement_system.repository;

import com.placement.placement_system.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // Find a company by its email
    Optional<Company> findByEmail(String email);

    // Check if a company already exists by email
    boolean existsByEmail(String email);
}
