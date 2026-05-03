package com.backendtic.service;

import com.backendtic.dto.MembroDTO;
import com.backendtic.model.Membro;
import java.util.List;

public interface MembroService {
    Membro cadastrar(MembroDTO dto);
    List<Membro> listar();
    Membro buscarPorId(Long id);
}
