package com.example.patientManagementSystem.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.patientManagementSystem.model.Vitals;
import com.example.patientManagementSystem.repository.VitalsRepository;

@Service
public class VitalsService {

    @Autowired
    private VitalsRepository repo;

    // Save vitals
    public Vitals addVitals(Vitals vitals) {
        vitals.setTimestamp(System.currentTimeMillis());
        return repo.save(vitals);
    }

    // Get all vitals of a patient
    public List<Vitals> getVitalsByPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }

    // 🔥 Get latest vitals (VERY IMPORTANT)
    public Vitals getLatestVitals(Long patientId) {
        List<Vitals> list = repo.findTop1ByPatientIdOrderByTimestampDesc(patientId);
        return list.isEmpty() ? null : list.get(0);
    }

    // 🚨 Get critical patients
    public List<Vitals> getCriticalVitals() {

        // Get all vitals
        List<Vitals> allVitals = repo.findAll();

        // Map to store latest vitals per patient
        Map<Long, Vitals> latestMap = new HashMap<>();

        for (Vitals v : allVitals) {
            Long patientId = v.getPatientId();

            if (!latestMap.containsKey(patientId) ||
                    v.getTimestamp() > latestMap.get(patientId).getTimestamp()) {
                latestMap.put(patientId, v);
            }
        }

        // Filter only critical ones
        return latestMap.values().stream()
                .filter(v -> v.getHeartRate() > 120 || v.getTemperature() > 102)
                .toList();
    }
}