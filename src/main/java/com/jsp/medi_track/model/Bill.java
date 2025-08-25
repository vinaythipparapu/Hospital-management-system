package com.jsp.medi_track.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bill {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long patientId;
	    private Long doctorId;

	    private String patientName;
	    private String doctorName;

	    private LocalDate date = LocalDate.now();

	    private double consultationFee;
	    private double testCharges;
	    private double medicineCharges;

	    private double totalAmount;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getPatientId() {
			return patientId;
		}

		public void setPatientId(Long patientId) {
			this.patientId = patientId;
		}

		public Long getDoctorId() {
			return doctorId;
		}

		public void setDoctorId(Long doctorId) {
			this.doctorId = doctorId;
		}

		public String getPatientName() {
			return patientName;
		}

		public void setPatientName(String patientName) {
			this.patientName = patientName;
		}

		public String getDoctorName() {
			return doctorName;
		}

		public void setDoctorName(String doctorName) {
			this.doctorName = doctorName;
		}

		public LocalDate getDate() {
			return date;
		}

		public void setDate(LocalDate date) {
			this.date = date;
		}

		public double getConsultationFee() {
			return consultationFee;
		}

		public void setConsultationFee(double consultationFee) {
			this.consultationFee = consultationFee;
		}

		public double getTestCharges() {
			return testCharges;
		}

		public void setTestCharges(double testCharges) {
			this.testCharges = testCharges;
		}

		public double getMedicineCharges() {
			return medicineCharges;
		}

		public void setMedicineCharges(double medicineCharges) {
			this.medicineCharges = medicineCharges;
		}

		public double getTotalAmount() {
			return totalAmount;
		}

		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}

		public Bill(Long id, Long patientId, Long doctorId, String patientName, String doctorName, LocalDate date,
				double consultationFee, double testCharges, double medicineCharges, double totalAmount) {
			super();
			this.id = id;
			this.patientId = patientId;
			this.doctorId = doctorId;
			this.patientName = patientName;
			this.doctorName = doctorName;
			this.date = date;
			this.consultationFee = consultationFee;
			this.testCharges = testCharges;
			this.medicineCharges = medicineCharges;
			this.totalAmount = totalAmount;
		}

		public Bill() {
			super();
		}
}
