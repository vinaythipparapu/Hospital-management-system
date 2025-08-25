package com.jsp.medi_track.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.medi_track.model.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

	List<Bill> findByPatientId(Long id);
}
