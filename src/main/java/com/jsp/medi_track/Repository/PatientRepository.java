package com.jsp.medi_track.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.medi_track.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{

}
