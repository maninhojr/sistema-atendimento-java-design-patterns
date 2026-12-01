package br.com.claiton.atendimento.handler;

import br.com.claiton.atendimento.model.Solicitacao;

/** Implementa o encaminhamento para o próximo responsável da cadeia. */
public abstract class AtendenteBase implements Atendente {
    private Atendente proximo;

    @Override
    public void definirProximo(Atendente proximo) {
        this.proximo = proximo;
    }

    protected boolean encaminhar(Solicitacao solicitacao) {
        if (proximo != null) {
            return proximo.atender(solicitacao);
        }
        System.out.println("[AVISO] Nenhum setor conseguiu tratar esta solicitação.");
        return false;
    }
}
