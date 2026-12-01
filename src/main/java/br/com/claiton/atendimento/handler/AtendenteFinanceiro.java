package br.com.claiton.atendimento.handler;

import br.com.claiton.atendimento.model.Solicitacao;
import br.com.claiton.atendimento.model.TipoSolicitacao;

public class AtendenteFinanceiro extends AtendenteBase {
    @Override
    public boolean atender(Solicitacao solicitacao) {
        if (solicitacao.getTipo() == TipoSolicitacao.FINANCEIRO) {
            System.out.println("[FINANCEIRO] Solicitação recebida e encaminhada para análise.");
            return true;
        }
        return encaminhar(solicitacao);
    }
}
