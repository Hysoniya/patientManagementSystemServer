package com.example.patientManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.patientManagementSystem.model.Vitals;

public interface VitalsRepository extends JpaRepository<Vitals, Long> {

    // Get all vitals for a patient
    List<Vitals> findByPatientId(Long patientId);

    // 🔥 Get latest vitals (VERY IMPORTANT)
    List<Vitals> findTop1ByPatientIdOrderByTimestampDesc(Long patientId);
}