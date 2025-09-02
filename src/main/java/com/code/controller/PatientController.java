package com.code.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Doctor;
import com.code.model.Patient;
import com.code.service.DoctorService;
import com.code.service.PatientService;

@RestController
@RequestMapping("/api")
public class PatientController {

	@Autowired
	PatientService patientService;

	@Autowired
	DoctorService doctorService;

	@GetMapping("/patients")
	public List<Patient> getPatientList() {
		return patientService.getAllPatients();
	}

	@GetMapping("/patients/{id}")
	public Patient getPatient(@PathVariable Long id) throws ResourceNotFoundException {
		Patient patient = patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("patient with id " + id + " does not exists."));
		return patient;
	}

	@PostMapping("/patient")
	public ResponseEntity<?> savePatient(@RequestBody Patient patient) {
	    System.out.println(patient.getDoctor() + " " + patient.getPatientName());

	    if (patient.getDoctor() == null || patient.getDoctor().getId() == null) {
	        return new ResponseEntity<>("Bad request: doctor is null or missing ID", HttpStatus.BAD_REQUEST);
	    }

	    Doctor doctor = doctorService.getDoctorById(patient.getDoctor().getId()).orElse(null);

	    System.out.println(doctor);
	    
	    if (doctor == null) {
	        return new ResponseEntity<>("Doctor ID " + patient.getDoctor().getId() + " does not exist", HttpStatus.BAD_REQUEST);
	    }

	    patient.setDoctor(doctor);
	    
	    System.out.println(patient);

	    Patient savedPatient = patientService.createPatient(patient);
	    
	    System.out.println(savedPatient);
	    return ResponseEntity.ok(savedPatient);
	}
	
	@PutMapping("/patient/{id}")
	public ResponseEntity<?> updatePatient(@PathVariable Long id, @RequestBody Patient newPatient) throws ResourceNotFoundException{
		return patientService.updatePatient(id, newPatient);
	}
	


}
