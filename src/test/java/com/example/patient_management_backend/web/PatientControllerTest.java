package com.example.patient_management_backend.web;

import com.example.patient_management_backend.dto.PatientDTO;
import com.example.patient_management_backend.service.PatientService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = PatientController.class)
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void list_returnsPage() throws Exception {
        Page<PatientDTO> page = new PageImpl<>(java.util.List.of());
        when(service.search(null,0,10)).thenReturn(page);

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isOk());
    }

    @Test
    void create_valid_returnsOk() throws Exception {
        PatientDTO dto = new PatientDTO();
        dto.setPid("PID-01");
        dto.setFirstName("A");
        dto.setLastName("B");
        dto.setDob(LocalDate.of(1990,1,1));

        when(service.create(any(PatientDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/api/patients")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}
