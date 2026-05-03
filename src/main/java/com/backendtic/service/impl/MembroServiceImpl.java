package com.backendtic.service.impl;

import com.backendtic.dto.MembroDTO;
import com.backendtic.model.Membro;
import com.backendtic.repository.MembroRepository;
import com.backendtic.service.MembroService;
import java.util.List;

public class MembroServiceImpl implements MembroService {

    private final MembroRepository membroRepository;

    public MembroServiceImpl(MembroRepository membroRepository) {
        this.membroRepository = membroRepository;
    }

    @Override
    public Membro cadastrar(MembroDTO dto) {
        Membro membro = new Membro();
        membro.setNome(dto.getNome());
        membro.setCpf(dto.getCpf());
        membro.setEmail(dto.getEmail());
        membro.setTelefone(dto.getTelefone());
        return membroRepository.salvar(membro);
    }

    @Override
    public List<Membro> listar() {
        return membroRepository.listarTodos();
    }

    @Override
    public Membro buscarPorId(Long id) {
        return membroRepository.buscarPorId(id).orElseThrow();
    }
}
