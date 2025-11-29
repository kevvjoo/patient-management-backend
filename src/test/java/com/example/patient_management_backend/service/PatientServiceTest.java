package com.example.patient_management_backend.service;

import com.example.patient_management_backend.model.Patient;
import com.example.patient_management_backend.dto.PatientDTO;
import com.example.patient_management_backend.repo.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PatientServiceTest {

    @InjectMocks
    private PatientService service;

    @Mock
    private PatientRepository repo;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_success() {
        PatientDTO dto = new PatientDTO();
        dto.setPid("PID-001");
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setDob(LocalDate.of(1990,1,1));

        when(repo.existsByPid("PID-001")).thenReturn(false);
        Patient saved = new Patient();
        saved.setId(1L);
        saved.setPid("PID-001");
        saved.setFirstName("John");
        saved.setLastName("Doe");
        saved.setDob(LocalDate.of(1990,1,1));
        when(repo.save(any(Patient.class))).thenReturn(saved);

        PatientDTO out = service.create(dto);
        assertNotNull(out);
        assertEquals(1L, out.getId());
        verify(repo, times(1)).save(any(Patient.class));
    }

    @Test
    void search_noQuery_returnsPage() {
        Page<Patient> page = new PageImpl<>(java.util.List.of(new Patient()));
        when(repo.findAll(any(Pageable.class))).thenReturn(page);

        Page<PatientDTO> res = service.search(null, 0, 10);
        assertNotNull(res);
        verify(repo).findAll(any(Pageable.class));
    }
}
