package com.example.laboratorio.service;

import com.example.laboratorio.model.Laboratorio;
import com.example.laboratorio.repository.LaboratorioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LaboratorioServiceImpl implements LaboratorioService {

    private final LaboratorioRepository laboratorioRepository;

    public LaboratorioServiceImpl(LaboratorioRepository laboratorioRepository) {
        this.laboratorioRepository = laboratorioRepository;
    }

    @Override
    public Laboratorio crear(Laboratorio laboratorio) {
        return laboratorioRepository.save(laboratorio);
    }

    @Override
    public List<Laboratorio> listar() {
        return laboratorioRepository.findAll();
    }

    @Override
    public Optional<Laboratorio> obtenerPorId(Long id) {
        return laboratorioRepository.findById(id);
    }

    @Override
    public Laboratorio actualizar(Long id, Laboratorio laboratorio) {
        laboratorio.setId(id);
        return laboratorioRepository.save(laboratorio);
    }

    @Override
    public void eliminar(Long id) {
        laboratorioRepository.deleteById(id);
    }
}
