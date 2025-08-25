package com.jsp.medi_track.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.medi_track.Repository.BillRepository;
import com.jsp.medi_track.model.Bill;

@Service
public class BillService {

	@Autowired
    private BillRepository billRepository;

    public Bill generateBill(Bill bill) {
        double total = bill.getConsultationFee() + bill.getTestCharges() + bill.getMedicineCharges();
        bill.setTotalAmount(total);
        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public List<Bill> getBillsByPatient(Long patientId) {
        return billRepository.findByPatientId(patientId);
    }
}
