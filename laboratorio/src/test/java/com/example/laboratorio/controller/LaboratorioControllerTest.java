package com.example.laboratorio.controller;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.service.LaboratorioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LaboratorioController.class)
class LaboratorioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LaboratorioService laboratorioService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void listarLaboratorios_ok() throws Exception {
        Mockito.when(laboratorioService.listar())
                .thenReturn(List.of(
                        new Laboratorio("Lab Central", "Santiago", "123", true)
                ));

        mockMvc.perform(get("/laboratorios"))
                .andExpect(status().isOk());
    }

    @Test
    void crearLaboratorio_ok() throws Exception {
        Laboratorio lab = new Laboratorio("Lab Central", "Santiago", "123", true);

        Mockito.when(laboratorioService.crear(any(Laboratorio.class)))
                .thenReturn(lab);

        mockMvc.perform(post("/laboratorios")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(lab)))
                .andExpect(status().isOk());
    }
}
