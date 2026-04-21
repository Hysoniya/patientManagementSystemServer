package com.example.patientManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.patientManagementSystem.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}