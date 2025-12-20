package com.example.laboratorio.controller;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.service.LaboratorioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laboratorios")
@CrossOrigin(origins = "http://localhost:4200") 
public class LaboratorioController {

    private final LaboratorioService laboratorioService;

    public LaboratorioController(LaboratorioService laboratorioService) {
        this.laboratorioService = laboratorioService;
    }

    @PostMapping
    public ResponseEntity<Laboratorio> crear(@RequestBody Laboratorio laboratorio) {
        return ResponseEntity.ok(laboratorioService.crear(laboratorio));
    }

    @GetMapping
    public ResponseEntity<List<Laboratorio>> listar() {
        return ResponseEntity.ok(laboratorioService.listar());
    }
}
