package com.code.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Doctor;
import com.code.repository.DoctorRepository;

@Service
public class DoctorService implements IDoctorService {

	@Autowired
	DoctorRepository doctorRepository;

	@Override
	public List<Doctor> findAllDoctors() {
		return doctorRepository.findAll();
	}

	@Override
	public Optional<Doctor> getDoctorById(Long id) {
		return doctorRepository.findById(id);
	}

	@Override
	public Doctor createDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	@Override
	public ResponseEntity<Doctor> updateDoctor(Long doctorId, Doctor newDoctor) throws ResourceNotFoundException {
		Doctor doctor = doctorRepository.findById(doctorId)
				.orElseThrow(() -> new ResourceNotFoundException("doctor with id " + doctorId + " does not exists."));
		doctor.setName(newDoctor.getName());
		doctor.setSpecialization(newDoctor.getSpecialization());
		doctor.setContactNumber(newDoctor.getContactNumber());
		doctor.setEmail(newDoctor.getEmail());
		doctor.setGender(newDoctor.getGender());
		doctor.setExperienceYears(newDoctor.getExperienceYears());
		doctor.setConsultationFee(newDoctor.getConsultationFee());
		doctorRepository.save(doctor);
		return ResponseEntity.ok(doctor);
	}

	@Override
	public ResponseEntity<Doctor> deleteDoctor(Long doctorId) {
		Optional<Doctor> optionalDoctor = doctorRepository.findById(doctorId);
		if (optionalDoctor.isPresent()) {
			Doctor doctor = optionalDoctor.get();
			doctorRepository.deleteById(doctorId);
			return ResponseEntity.ok(doctor);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
