package com.hospital.hospital_backend.controller;

import com.hospital.hospital_backend.entity.Patient;
import com.hospital.hospital_backend.entity.Doctor;
import com.hospital.hospital_backend.entity.Staff;
import com.hospital.hospital_backend.entity.Bed;
import com.hospital.hospital_backend.repository.PatientRepository;
import com.hospital.hospital_backend.repository.DoctorRepository;
import com.hospital.hospital_backend.repository.StaffRepository;
import com.hospital.hospital_backend.repository.BedRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private BedRepository bedRepository;

    // ✅ Get all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ✅ Get patient by ID
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    // ✅ Create new patient
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        // Attach Doctor
        if (patient.getDoctor() != null && patient.getDoctor().getId() != null) {
            Optional<Doctor> doctor = doctorRepository.findById(patient.getDoctor().getId());
            doctor.ifPresent(patient::setDoctor);
        }

        // Attach Staff
        if (patient.getStaff() != null && patient.getStaff().getId() != null) {
            Optional<Staff> staff = staffRepository.findById(patient.getStaff().getId());
            staff.ifPresent(patient::setStaff);
        }

        // Attach Bed
        if (patient.getBed() != null && patient.getBed().getId() != null) {
            Optional<Bed> bed = bedRepository.findById(patient.getBed().getId());
            bed.ifPresent(patient::setBed);
        }

        return patientRepository.save(patient);
    }

    // ✅ Update patient
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient updatedPatient) {
        return patientRepository.findById(id).map(patient -> {
            patient.setName(updatedPatient.getName());
            patient.setAge(updatedPatient.getAge());
            patient.setDisease(updatedPatient.getDisease());
            patient.setContact(updatedPatient.getContact());

            // Update linked doctor
            if (updatedPatient.getDoctor() != null && updatedPatient.getDoctor().getId() != null) {
                doctorRepository.findById(updatedPatient.getDoctor().getId())
                        .ifPresent(patient::setDoctor);
            }

            // Update linked staff
            if (updatedPatient.getStaff() != null && updatedPatient.getStaff().getId() != null) {
                staffRepository.findById(updatedPatient.getStaff().getId())
                        .ifPresent(patient::setStaff);
            }

            // Update linked bed
            if (updatedPatient.getBed() != null && updatedPatient.getBed().getId() != null) {
                bedRepository.findById(updatedPatient.getBed().getId())
                        .ifPresent(patient::setBed);
            }

            return patientRepository.save(patient);
        }).orElse(null);
    }
      @GetMapping("/search")
public List<Patient> searchPatients(@RequestParam(required = false) String name) {
    if (name == null || name.isEmpty()) {
        return patientRepository.findAll(); // show all if no name entered
    }
    return patientRepository.findByNameContainingIgnoreCase(name);
}



    // ✅ Delete patient
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return "Patient deleted successfully.";
        }
        return "Patient not found.";
    }
}
