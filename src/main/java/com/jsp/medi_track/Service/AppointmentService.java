package com.jsp.medi_track.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.medi_track.Repository.AppointmentRepository;
import com.jsp.medi_track.model.Appointment;

@Service
public class AppointmentService {

	@Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment book(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getByPatientId(Long id) {
        return appointmentRepository.findByPatientId(id);
    }

    public List<Appointment> getByDoctorId(Long id) {
        return appointmentRepository.findByDoctorId(id);
    }

    public Appointment updateStatus(Long id, String status) {
        Appointment a = appointmentRepository.findById(id).orElse(null);
        if (a != null) {
            a.setStatus(status.toUpperCase());
            return appointmentRepository.save(a);
        }
        return null;
    }
}
