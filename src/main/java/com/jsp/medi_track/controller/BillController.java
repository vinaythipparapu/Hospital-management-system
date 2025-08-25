package com.jsp.medi_track.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.medi_track.Service.BillService;
import com.jsp.medi_track.model.Bill;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins="*")
public class BillController {

	 @Autowired
	    private BillService billService;

	    @PostMapping
	    public Bill create(@RequestBody Bill bill) {
	        return billService.generateBill(bill);
	    }

	    @GetMapping
	    public List<Bill> getAll() {
	        return billService.getAllBills();
	    }

	    @GetMapping("/patient/{id}")
	    public List<Bill> getByPatient(@PathVariable Long id) {
	        return billService.getBillsByPatient(id);
	    }
}
