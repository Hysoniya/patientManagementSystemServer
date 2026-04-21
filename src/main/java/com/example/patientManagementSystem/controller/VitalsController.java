package com.example.patientManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.patientManagementSystem.model.Vitals;
import com.example.patientManagementSystem.service.VitalsService;

@RestController
@RequestMapping("/api/vitals")
@CrossOrigin
public class VitalsController {

    @Autowired
    private VitalsService service;

    // ➕ Add vitals
    @PostMapping
    public Vitals addVitals(@RequestBody Vitals vitals) {
        return service.addVitals(vitals);
    }

    // 📋 Get all vitals for a patient
    @GetMapping("/{patientId}")
    public List<Vitals> getVitals(@PathVariable Long patientId) {
        return service.getVitalsByPatient(patientId);
    }

    // 🔥 Get latest vitals (REAL-TIME use)
    @GetMapping("/latest/{patientId}")
    public Vitals getLatest(@PathVariable Long patientId) {
        return service.getLatestVitals(patientId);
    }

    // 🚨 Get critical patients
    @GetMapping("/critical")
    public List<Vitals> getCritical() {
        return service.getCriticalVitals();
    }
}