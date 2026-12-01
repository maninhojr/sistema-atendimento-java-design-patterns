package br.com.claiton.atendimento.handler;

import br.com.claiton.atendimento.model.Solicitacao;

/** Último elo: recebe solicitações que não foram reconhecidas pelos setores anteriores. */
public class AtendenteGeral extends AtendenteBase {
    @Override
    public boolean atender(Solicitacao solicitacao) {
        System.out.println("[ATENDIMENTO GERAL] Solicitação recebida para triagem: "
                + "vamos identificar o setor responsável.");
        return true;
    }
}
