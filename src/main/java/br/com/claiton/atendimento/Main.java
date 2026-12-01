package br.com.claiton.atendimento;

import br.com.claiton.atendimento.handler.Atendente;
import br.com.claiton.atendimento.handler.AtendenteAdministrativo;
import br.com.claiton.atendimento.handler.AtendenteFinanceiro;
import br.com.claiton.atendimento.handler.AtendenteGeral;
import br.com.claiton.atendimento.handler.AtendenteTecnico;
import br.com.claiton.atendimento.model.Solicitacao;
import br.com.claiton.atendimento.model.TipoSolicitacao;

import java.util.Scanner;

/** Ponto de entrada do Sistema de Atendimento com Chain of Responsibility. */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Atendente cadeia = montarCadeia();

        System.out.println("============================================");
        System.out.println("       SISTEMA DE ATENDIMENTO - JAVA");
        System.out.println("          Chain of Responsibility");
        System.out.println("============================================");

        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            int opcao = lerOpcao();

            if (opcao == 0) {
                continuar = false;
                System.out.println("\nAtendimento encerrado. Obrigado!");
                continue;
            }

            TipoSolicitacao tipo = converterTipo(opcao);
            if (tipo == null) {
                System.out.println("Opção inválida. Escolha uma opção de 0 a 4.\n");
                continue;
            }

            System.out.print("Descreva sua solicitação: ");
            String descricao = scanner.nextLine().trim();
            if (descricao.isBlank()) {
                System.out.println("A descrição não pode ficar vazia. Tente novamente.\n");
                continue;
            }

            Solicitacao solicitacao = new Solicitacao(tipo, descricao);
            System.out.println("\nSolicitação registrada em "
                    + solicitacao.getDataCriacaoFormatada() + ".");
            System.out.println("Descrição: " + solicitacao.getDescricao());
            System.out.println("Encaminhamento:");
            cadeia.atender(solicitacao);
            System.out.println("--------------------------------------------\n");
        }

        scanner.close();
    }

    private static Atendente montarCadeia() {
        Atendente financeiro = new AtendenteFinanceiro();
        Atendente tecnico = new AtendenteTecnico();
        Atendente administrativo = new AtendenteAdministrativo();
        Atendente geral = new AtendenteGeral();

        financeiro.definirProximo(tecnico);
        tecnico.definirProximo(administrativo);
        administrativo.definirProximo(geral);

        return financeiro;
    }

    private static void exibirMenu() {
        System.out.println("Selecione o tipo de solicitação:");
        System.out.println("1 - Financeiro");
        System.out.println("2 - Suporte técnico");
        System.out.println("3 - Administrativo");
        System.out.println("4 - Outro assunto");
        System.out.println("0 - Sair");
        System.out.print("Opção: ");
    }

    private static int lerOpcao() {
        String entrada = scanner.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static TipoSolicitacao converterTipo(int opcao) {
        return switch (opcao) {
            case 1 -> TipoSolicitacao.FINANCEIRO;
            case 2 -> TipoSolicitacao.TECNICO;
            case 3 -> TipoSolicitacao.ADMINISTRATIVO;
            case 4 -> TipoSolicitacao.OUTRO;
            default -> null;
        };
    }
}
