package com.Grupo.ProjetoAcessibilidade.repository;

import com.Grupo.ProjetoAcessibilidade.model.HistoricoRotas;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface HistoricoRotasRepository extends MongoRepository<HistoricoRotas, String> {
    List<HistoricoRotas> findByUsuarioIdOrderByDataAcessoDesc(String usuarioId);
}
