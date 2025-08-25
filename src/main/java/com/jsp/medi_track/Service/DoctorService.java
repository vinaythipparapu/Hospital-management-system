package com.jsp.medi_track.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.medi_track.Repository.DoctorRepository;
import com.jsp.medi_track.model.Doctor;

@Service
public class DoctorService {

	 @Autowired
	    private DoctorRepository doctorRepository;

	    public Doctor addDoctor(Doctor doctor) {
	        return doctorRepository.save(doctor);
	    }

	    public List<Doctor> getAllDoctors() {
	        return doctorRepository.findAll();
	    }

	    public Doctor getDoctorById(Long id) {
	        return doctorRepository.findById(id).orElse(null);
	    }
	    
	    public Doctor updateDoctor(Long id, Doctor updated) {
	        Doctor existing = doctorRepository.findById(id).orElse(null);
	        if (existing != null) {
	            existing.setFullName(updated.getFullName());
	            existing.setSpecialization(updated.getSpecialization());
	            existing.setContact(updated.getContact());
	            existing.setEmail(updated.getEmail());
	            existing.setAvailability(updated.getAvailability());
	            return doctorRepository.save(existing);
	        }
	        return null;
	    }

	    public String deleteDoctor(Long id) {
	        doctorRepository.deleteById(id);
	        return "Doctor removed successfully";
	    }
}
