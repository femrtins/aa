package com.Grupo.ProjetoAcessibilidade.service;

import com.Grupo.ProjetoAcessibilidade.dto.RotaDTO;
import com.Grupo.ProjetoAcessibilidade.exceptions.ResourceNotFound;
import com.Grupo.ProjetoAcessibilidade.exceptions.ValhallaCommunicationException;
import com.Grupo.ProjetoAcessibilidade.exceptions.ValhallaNoRouteFoundException;
import com.Grupo.ProjetoAcessibilidade.model.Ponto;
import com.Grupo.ProjetoAcessibilidade.model.Rota;
import com.Grupo.ProjetoAcessibilidade.repository.RotaRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importe esta anotação

import java.util.ArrayList;
import java.util.List;

@Service
public class RotaService {

    private final RotaRepository rotaRepository;
    private final ValhallaService valhallaService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RotaService(RotaRepository rotaRepository, ValhallaService valhallaService) {
        this.rotaRepository = rotaRepository;
        this.valhallaService = valhallaService;
    }

    public List<Rota> listar() {
        return rotaRepository.findAll();
    }

    public Rota buscarPorId(String id) {
        return rotaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Rota não encontrada com o ID: " + id));
    }

    @Transactional
    public Rota salvar(RotaDTO dto) {
        Rota novaRota = new Rota();
        novaRota.setOrigem(dto.origem().toPonto());
        novaRota.setDestino(dto.destino().toPonto());

        try {
            String rotaValhallaJson = valhallaService.getAccessibleRoute(novaRota.getOrigem(), novaRota.getDestino()).block();
            JsonNode root = objectMapper.readTree(rotaValhallaJson);
            novaRota.setDistancia(root.at("/trip/legs/0/distance").asText());
            novaRota.setDuracao(root.at("/trip/legs/0/time").asText());
        } catch (JsonProcessingException e) {
            throw new ValhallaCommunicationException("Falha ao processar JSON do Valhalla.");
        }

        return rotaRepository.save(novaRota);
    }
    @Transactional
    public Rota atualizar(String id, RotaDTO dto) {
        Rota rotaExistente = buscarPorId(id);

        rotaExistente.setOrigem(dto.origem().toPonto());
        rotaExistente.setDestino(dto.destino().toPonto());

        try {
            String rotaValhallaJson = valhallaService.getAccessibleRoute(rotaExistente.getOrigem(), rotaExistente.getDestino()).block();
            JsonNode root = objectMapper.readTree(rotaValhallaJson);
            rotaExistente.setDistancia(root.at("/trip/legs/0/distance").asText());
            rotaExistente.setDuracao(root.at("/trip/legs/0/time").asText());
        } catch (JsonProcessingException e) {
            throw new ValhallaCommunicationException("Falha ao processar JSON do Valhalla.");
        }

        return rotaRepository.save(rotaExistente);
    }

    @Transactional
    public void deletar(String id) {
        Rota rotaExistente = buscarPorId(id);
        rotaRepository.delete(rotaExistente);
    }


}