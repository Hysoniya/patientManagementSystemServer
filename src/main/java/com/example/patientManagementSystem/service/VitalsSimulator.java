package com.example.patientManagementSystem.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.patientManagementSystem.model.Patient;
import com.example.patientManagementSystem.model.Vitals;
import com.example.patientManagementSystem.repository.PatientRepository;
import com.example.patientManagementSystem.repository.VitalsRepository;

@Component
public class VitalsSimulator {

    @Autowired
    private VitalsRepository vitalsRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private WebSocketService webSocketService;

    private Random random = new Random();

    @Scheduled(fixedRate = 3000)
    public void generateVitals() {

        List<Patient> patients = patientRepo.findAll();

        for (Patient p : patients) {

            Vitals v = new Vitals();
            v.setPatientId(p.getId());

            // 🎲 PURE RANDOM VALUES
            int heartRate = random.nextInt(180);
            double temperature = random.nextDouble() * 110;
            int bp = random.nextInt(200);

            v.setHeartRate(heartRate);
            v.setTemperature(temperature);
            v.setBloodPressure(bp);
            v.setTimestamp(System.currentTimeMillis());

            vitalsRepo.save(v);

            // 🔥 SEND LIVE VITALS
            webSocketService.sendVitals(v);
        }

        // 🔥 SEND PATIENT LIST (for auto refresh UI)
        webSocketService.sendPatients(patients);

        // 🔥 CALCULATE CRITICAL PATIENTS (latest per patient)
        List<Vitals> allVitals = vitalsRepo.findAll();
        Map<Long, Vitals> latestMap = new HashMap<>();

        for (Vitals v : allVitals) {
            Long id = v.getPatientId();

            if (!latestMap.containsKey(id) ||
                    v.getTimestamp() > latestMap.get(id).getTimestamp()) {
                latestMap.put(id, v);
            }
        }

        List<Vitals> critical = latestMap.values().stream()
                .filter(v -> v.getHeartRate() > 120 || v.getTemperature() > 102)
                .toList();

        // 🔥 SEND CRITICAL ALERTS
        webSocketService.sendCritical(critical);
    }
}