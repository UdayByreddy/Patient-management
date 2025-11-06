package com.pm.patientService.repository;

import com.pm.patientService.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRespository extends JpaRepository<Patient, UUID> {
    boolean existsByEmail(String Email);
    boolean existsByEmailAndIdNot(String Email,UUID id);
}
