package br.com.claiton.atendimento.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/** Representa uma solicitação registrada no atendimento. */
public class Solicitacao {
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final TipoSolicitacao tipo;
    private final String descricao;
    private final LocalDateTime dataCriacao;

    public Solicitacao(TipoSolicitacao tipo, String descricao) {
        this.tipo = Objects.requireNonNull(tipo, "O tipo da solicitação é obrigatório.");
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição não pode ficar vazia.");
        }
        this.descricao = descricao.trim();
        this.dataCriacao = LocalDateTime.now();
    }

    public TipoSolicitacao getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getDataCriacaoFormatada() {
        return dataCriacao.format(FORMATO_DATA);
    }
}
