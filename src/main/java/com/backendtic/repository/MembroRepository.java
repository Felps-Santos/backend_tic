package com.backendtic.repository;

import com.backendtic.model.Membro;
import java.util.List;
import java.util.Optional;

public interface MembroRepository {
    Membro salvar(Membro membro);
    List<Membro> listarTodos();
    Optional<Membro> buscarPorId(Long id);
}
