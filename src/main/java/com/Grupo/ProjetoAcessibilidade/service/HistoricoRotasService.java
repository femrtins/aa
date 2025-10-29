package com.Grupo.ProjetoAcessibilidade.service;

import com.Grupo.ProjetoAcessibilidade.model.HistoricoRotas;
import com.Grupo.ProjetoAcessibilidade.repository.HistoricoRotasRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HistoricoRotasService {

    private final HistoricoRotasRepository historicoRotaRepository;

    public HistoricoRotasService(HistoricoRotasRepository historicoRotaRepository) {
        this.historicoRotaRepository = historicoRotaRepository;
    }

    public void adicionarAoHistorico(String usuarioId, String rotaId) {

        HistoricoRotas historico = new HistoricoRotas();
        historico.setUsuarioId(usuarioId);
        historico.setRotaId(rotaId);
        historico.setDataAcesso(LocalDateTime.now());
        historicoRotaRepository.save(historico);

        List<HistoricoRotas> historicos = historicoRotaRepository
                .findByUsuarioIdOrderByDataAcessoDesc(usuarioId);

        if (historicos.size() > 5) {
            List<HistoricoRotas> paraRemover = historicos.subList(5, historicos.size());
            historicoRotaRepository.deleteAll(paraRemover);
        }
    }

    public List<HistoricoRotas> listarHistorico(String usuarioId) {
        return historicoRotaRepository.findByUsuarioIdOrderByDataAcessoDesc(usuarioId);
    }
}
