package com.example.patientManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.patientManagementSystem.model.Patient;
import com.example.patientManagementSystem.model.Vitals;

@Service
public class WebSocketService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // send vitals update
    public void sendVitals(Vitals vitals) {
        messagingTemplate.convertAndSend("/topic/vitals", vitals);
    }

    // send full patient list
    public void sendPatients(List<Patient> patients) {
        messagingTemplate.convertAndSend("/topic/patients", patients);
    }

    // send critical alerts
    public void sendCritical(List<Vitals> critical) {
        messagingTemplate.convertAndSend("/topic/critical", critical);
    }
}