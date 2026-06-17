package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Doctor;
import com.nit.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public void addDoctors(List<Doctor> doctors) {

        List<Doctor> savedDoctors = doctorRepository.saveAll(doctors);

        if (!savedDoctors.isEmpty()) {

            IO.println("Doctors Added Successfully...");

            savedDoctors.forEach(doc ->
                    IO.println("Doctor : " + doc.getDoctorName()+ " | ID : " + doc.getDoctorId()));
        }
        else {
            IO.println("Failure : Doctors not added");
        }
    }
    public List<Doctor> getDoctorsByNameLike(String pattern) {
        return doctorRepository.findByDoctorNameLike(pattern);
    }

    public List<Doctor> getDoctorsBySpecializations(List<String> specializations) {
        return doctorRepository.findBySpecializationIn(specializations);
    }

    public List<Doctor> getDoctorsByNameStartingWith(String prefix) {
        return doctorRepository.findByDoctorNameStartingWith(prefix);
    }

    public List<Doctor> getDoctorsByNameEndingWith(String suffix) {
        return doctorRepository.findByDoctorNameEndingWith(suffix);
    }

    public List<Doctor> getDoctorsByCities(List<String> cities) {
        return doctorRepository.findByCityIn(cities);
    }

    public List<Doctor> getDoctorsByHospitalLike(String pattern) {
        return doctorRepository.findByHospitalNameLike(pattern);
    }

    public List<Doctor> getDoctorsByEmailDomain(String domain) {
        return doctorRepository.findByEmailEndingWith(domain);
    }

    public List<Doctor> getDoctorsBySpecializationStartingWith(String prefix) {
        return doctorRepository.findBySpecializationStartingWith(prefix);
    }
    
    public void updateDoctorCity(Long doctorId, String city) {

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        doctor.setCity(city);

        doctorRepository.save(doctor);
    }
    
    public Optional<Doctor> getDoctorById(Long doctorId) {
        return doctorRepository.findById(doctorId);
    }
}