package br.com.claiton.atendimento.handler;

import br.com.claiton.atendimento.model.Solicitacao;
import br.com.claiton.atendimento.model.TipoSolicitacao;

public class AtendenteTecnico extends AtendenteBase {
    @Override
    public boolean atender(Solicitacao solicitacao) {
        if (solicitacao.getTipo() == TipoSolicitacao.TECNICO) {
            System.out.println("[SUPORTE TÉCNICO] Solicitação recebida e encaminhada para análise.");
            return true;
        }
        return encaminhar(solicitacao);
    }
}
