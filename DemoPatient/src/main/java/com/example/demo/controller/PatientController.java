package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Patient;
import com.example.demo.service.PatientService;

@RestController
public class PatientController {

	@Autowired
	private PatientService ps;
	
	@GetMapping("display")
	public List<Patient> displayPatients() {
		return ps.display();
	}
	
	@PostMapping("add")
	public void addPatient(Patient p) {
		ps.add(p);
	}
}
