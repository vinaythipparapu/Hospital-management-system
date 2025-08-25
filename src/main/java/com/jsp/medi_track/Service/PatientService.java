package com.jsp.medi_track.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.medi_track.Repository.PatientRepository;
import com.jsp.medi_track.model.Patient;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientRepository;
	
	public Patient addPatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public List<Patient> getAllPatients(){
		return patientRepository.findAll();
	}
	
	public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    public Patient updatePatient(Long id, Patient updated) {
        Patient existing = patientRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setFullName(updated.getFullName());
            existing.setAge(updated.getAge());
            existing.setContact(updated.getContact());
            existing.setAddress(updated.getAddress());
            existing.setGender(updated.getGender());
            existing.setEmail(updated.getEmail());
            existing.setBloodGroup(updated.getBloodGroup());
            return patientRepository.save(existing);
        }
        return null;
    }

    public String deletePatient(Long id) {
        patientRepository.deleteById(id);
        return "Patient removed successfully";
    }
}
