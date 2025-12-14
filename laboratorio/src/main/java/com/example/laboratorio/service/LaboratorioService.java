package com.example.laboratorio.service;

import com.example.laboratorio.model.Laboratorio;

import java.util.List;
import java.util.Optional;

public interface LaboratorioService {

    Laboratorio crear(Laboratorio laboratorio);

    List<Laboratorio> listar();

    Optional<Laboratorio> obtenerPorId(Long id);

    Laboratorio actualizar(Long id, Laboratorio laboratorio);

    void eliminar(Long id);
}
