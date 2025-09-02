package com.code.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.code.exception.ResourceNotFoundException;
import com.code.model.Doctor;
import com.code.service.IDoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class DoctorController {

    @Autowired
    IDoctorService doctorService;

    @GetMapping("/doctors")
    public List<Doctor> getDoctorList() {
        return doctorService.findAllDoctors();
    }

    @GetMapping("/doctors/{id}")
    public Doctor getDoctor(@PathVariable Long id) throws ResourceNotFoundException {
        Doctor doctor = doctorService.getDoctorById(id).orElseThrow(()-> new ResourceNotFoundException("doctor with id "+id+" does not exists."));
        return doctor;
    }

    @PostMapping("/doctor")
    public ResponseEntity<Doctor> saveDoctor(@Valid @RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.createDoctor(doctor);
        return ResponseEntity.ok(savedDoctor);
    }

    @PutMapping("/doctor/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @Valid @RequestBody Doctor doctor) throws ResourceNotFoundException {
        return doctorService.updateDoctor(id, doctor);
    }

    @DeleteMapping("/doctor/{id}")
    public ResponseEntity<Doctor> deleteDoctor(@PathVariable Long id) {
        return doctorService.deleteDoctor(id);
    }
}
