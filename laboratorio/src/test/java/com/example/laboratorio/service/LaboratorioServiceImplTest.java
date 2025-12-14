package com.example.laboratorio.service;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.repository.LaboratorioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LaboratorioServiceImplTest {

    @Mock
    private LaboratorioRepository laboratorioRepository;

    @InjectMocks
    private LaboratorioServiceImpl laboratorioService;

    @Test
    void crearLaboratorio_ok() {
        Laboratorio laboratorio = new Laboratorio(
                "Lab Norte",
                "Calle Norte 456",
                "912345678",
                true
        );

        when(laboratorioRepository.save(any(Laboratorio.class)))
                .thenReturn(laboratorio);

        Laboratorio resultado = laboratorioService.crear(laboratorio);

        assertNotNull(resultado);
        assertEquals("Lab Norte", resultado.getNombre());
    }
}
