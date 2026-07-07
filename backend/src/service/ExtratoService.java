package service;

import model.entities.Conta;
import model.entities.Movimentacao;

import java.util.List;

public class ExtratoService {

    public void imprimirExtrato(Conta conta) {

        System.out.println();
        System.out.println("=========================================");
        System.out.println("           EXTRATO DA CONTA");
        System.out.println("=========================================");

        System.out.println("Conta.....: " + conta.getNumero());
        System.out.println("Cliente...: " + conta.getCliente().getNome());
        System.out.println("Agência...: " + conta.getAgencia().getNumero());
        System.out.println("-----------------------------------------");

        List<Movimentacao> movimentacoes = conta.getMovimentacoes();

        if (movimentacoes.isEmpty()) {

            System.out.println("Nenhuma movimentação encontrada.");

        } else {

            for (Movimentacao movimentacao : movimentacoes) {
                System.out.println(movimentacao);
            }

        }

        System.out.println("-----------------------------------------");
        System.out.printf("Saldo Atual: R$ %.2f%n", conta.getSaldo());
        System.out.println("=========================================");

    }

    public void listarMovimentacoes(Conta conta) {

        for (Movimentacao movimentacao : conta.getMovimentacoes()) {
            System.out.println(movimentacao);
        }

    }

    public double consultarSaldo(Conta conta) {
        return conta.getSaldo();
    }

}