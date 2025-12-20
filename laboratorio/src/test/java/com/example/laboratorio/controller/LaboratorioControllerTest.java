package com.example.laboratorio.controller;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.service.LaboratorioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LaboratorioController.class)
public class LaboratorioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LaboratorioService laboratorioService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCrear() throws Exception {
        Laboratorio lab = new Laboratorio("Test", "Ciudad", "Direccion", true);
        when(laboratorioService.crear(any(Laboratorio.class))).thenReturn(lab);

        mockMvc.perform(post("/laboratorios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(lab)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Test"));
    }

    @Test
    void testListar() throws Exception {
        when(laboratorioService.listar()).thenReturn(Arrays.asList(new Laboratorio()));

        mockMvc.perform(get("/laboratorios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}