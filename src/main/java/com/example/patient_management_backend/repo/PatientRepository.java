package com.example.patient_management_backend.repo;

import com.example.patient_management_backend.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByPid(String pid);

    Page<Patient> findByPidContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String pid, String firstName, String lastName, Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE " +
            "LOWER(p.pid) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Patient> findBySearchQuery(@Param("query") String query, Pageable pageable);

}