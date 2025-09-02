package com.code.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Doctor;

public interface IDoctorService {

public List<Doctor> findAllDoctors();

public Optional<Doctor> getDoctorById(Long id);

public Doctor createDoctor(Doctor doctor);

public ResponseEntity<Doctor> updateDoctor(Long doctorId, Doctor doctorDetails) throws ResourceNotFoundException ;

public ResponseEntity<Doctor> deleteDoctor(Long doctorId);

}
