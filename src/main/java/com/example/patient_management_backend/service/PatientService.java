package com.example.patient_management_backend.service;

import com.example.patient_management_backend.model.Patient;
import com.example.patient_management_backend.dto.PatientDTO;
import com.example.patient_management_backend.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public PatientDTO create(PatientDTO dto) {
        if (patientRepository.existsByPid(dto.getPid())) {
            throw new IllegalArgumentException("PID already exists");
        }
        Patient p = toEntity(dto);
        Patient saved = patientRepository.save(p);
        return toDto(saved);
    }

    public PatientDTO update(Long id, PatientDTO dto) {
        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));

        existing.setPid(dto.getPid());
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setDob(dto.getDob());
        existing.setGender(dto.getGender());
        existing.setPhone(dto.getPhone());
        existing.setAddress(dto.getAddress());
        existing.setSuburb(dto.getSuburb());
        existing.setState(dto.getState());
        existing.setPostcode(dto.getPostcode());

        Patient saved = patientRepository.save(existing);

        return toDto(saved);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }

    public Optional<PatientDTO> findById(Long id) {
        return patientRepository.findById(id).map(this::toDto);
    }

    public Page<PatientDTO> search(String q, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("firstName").ascending());
        Page<Patient> p;

        if (q == null || q.isBlank()) {
            p = patientRepository.findAll(pageable);
        } else {
            String searchQuery = q.toLowerCase();
            p = patientRepository.findBySearchQuery(searchQuery, pageable);
        }
        return p.map(this::toDto);
    }

    // Mapping helpers (manual)
    private PatientDTO toDto(Patient p) {
        PatientDTO d = new PatientDTO();
        d.setId(p.getId());
        d.setPid(p.getPid());
        d.setFirstName(p.getFirstName());
        d.setLastName(p.getLastName());
        d.setDob(p.getDob());
        d.setGender(p.getGender());
        d.setPhone(p.getPhone());
        d.setAddress(p.getAddress());
        d.setSuburb(p.getSuburb());
        d.setState(p.getState());
        d.setPostcode(p.getPostcode());

        return d;
    }

    private Patient toEntity(PatientDTO d) {
        Patient p = new Patient();
        p.setPid(d.getPid());
        p.setFirstName(d.getFirstName());
        p.setLastName(d.getLastName());
        p.setDob(d.getDob());
        p.setGender(d.getGender());
        p.setPhone(d.getPhone());
        p.setAddress(d.getAddress());
        p.setSuburb(d.getSuburb());
        p.setState(d.getState());
        p.setPostcode(d.getPostcode());

        return p;
    }
}
