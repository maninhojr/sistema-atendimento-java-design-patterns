package br.com.claiton.atendimento.handler;

import br.com.claiton.atendimento.model.Solicitacao;

/** Contrato comum dos responsáveis que participam da cadeia de atendimento. */
public interface Atendente {
    void definirProximo(Atendente proximo);
    boolean atender(Solicitacao solicitacao);
}
