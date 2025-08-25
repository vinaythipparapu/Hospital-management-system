package com.jsp.medi_track.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.medi_track.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

}
