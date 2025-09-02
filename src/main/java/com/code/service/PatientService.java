package com.code.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Doctor;
import com.code.model.Patient;
import com.code.repository.DoctorRepository;
import com.code.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	PatientRepository patientRepo;

	@Autowired
	DoctorRepository doctorRepo;

	public List<Patient> getAllPatients() {
		return patientRepo.findAll();
	}

	public Optional<Patient> getPatientById(Long id) {
		return patientRepo.findById(id);
	}

	public Patient createPatient(Patient patient) {
		System.out.println(patient);
		return patientRepo.save(patient);
	}

	public ResponseEntity<?> updatePatient(Long patientId, Patient newPatient) throws ResourceNotFoundException {

		Patient patient = patientRepo.findById(patientId)
				.orElseThrow(() -> new ResourceNotFoundException("patient with id " + patientId + " does not exists."));
		patient.setAge(newPatient.getAge());
		patient.setDisease(newPatient.getDisease());
		patient.setPatientName(newPatient.getPatientName());

		Doctor doctor = doctorRepo.findById(newPatient.getDoctor().getId()).orElse(null);

		if (doctor == null) {
			return new ResponseEntity<>("Doctor ID " + newPatient.getDoctor().getId() + " does not exist",
					HttpStatus.BAD_REQUEST);
		}

		patient.setDoctor(doctor);
		patientRepo.save(patient);
		return ResponseEntity.ok(patient);
	}

}
