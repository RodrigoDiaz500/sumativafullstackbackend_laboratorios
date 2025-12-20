package com.example.laboratorio;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LaboratorioApplicationTests {

    @Test
    void contextLoads() {
        // Test de humo para verificar que el contexto de Spring carga
    }
    
    @Test
    void mainTest() {
        // Esto ayuda a cubrir la línea del método main
        LaboratorioApplication.main(new String[] {});
    }
}