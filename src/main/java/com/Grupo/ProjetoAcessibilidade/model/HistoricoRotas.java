package com.Grupo.ProjetoAcessibilidade.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "historico_rotas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoRotas {

    @Id
    private String id;

    private String usuarioId;
    private String rotaId;
    private LocalDateTime dataAcesso;
}
