package com.example.laboratorio.service;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.repository.LaboratorioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LaboratorioServiceTest {

    @Mock
    private LaboratorioRepository repository;

    
    @InjectMocks
    private LaboratorioServiceImpl service; 

    @Test
    void testCrear() {
        Laboratorio lab = new Laboratorio("BioLab", "Quito", "Av. 1", true);
        when(repository.save(any(Laboratorio.class))).thenReturn(lab);

        Laboratorio resultado = service.crear(lab);

        assertNotNull(resultado);
        assertEquals("BioLab", resultado.getNombre());
        verify(repository).save(any(Laboratorio.class));
    }

    @Test
    void testListar() {
        when(repository.findAll()).thenReturn(Arrays.asList(new Laboratorio(), new Laboratorio()));

        List<Laboratorio> resultado = service.listar();

        assertEquals(2, resultado.size());
        verify(repository).findAll();
    }
}