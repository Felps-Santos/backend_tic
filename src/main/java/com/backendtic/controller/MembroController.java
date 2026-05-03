package com.backendtic.controller;

import com.backendtic.dto.MembroDTO;
import com.backendtic.model.Membro;
import com.backendtic.service.MembroService;
import java.util.List;

public class MembroController {

    private final MembroService membroService;

    public MembroController(MembroService membroService) {
        this.membroService = membroService;
    }

    public Membro cadastrar(MembroDTO dto) {
        return membroService.cadastrar(dto);
    }

    public List<Membro> listar() {
        return membroService.listar();
    }

    public Membro buscarPorId(Long id) {
        return membroService.buscarPorId(id);
    }
}
