package com.jsp.medi_track.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.medi_track.Service.AppointmentService;
import com.jsp.medi_track.model.Appointment;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins="*")
public class AppointmentController {

	@Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        return appointmentService.book(appointment);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return appointmentService.getAll();
    }

    @GetMapping("/patient/{id}")
    public List<Appointment> getByPatient(@PathVariable Long id) {
        return appointmentService.getByPatientId(id);
    }

    @GetMapping("/doctor/{id}")
    public List<Appointment> getByDoctor(@PathVariable Long id) {
        return appointmentService.getByDoctorId(id);
    }

    @PutMapping("/{id}/{status}")
    public Appointment updateStatus(@PathVariable Long id, @PathVariable String status) {
        return appointmentService.updateStatus(id, status);
    }
}
