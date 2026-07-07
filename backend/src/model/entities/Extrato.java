package model.entities;

import java.util.ArrayList;
import java.util.List;

public class Extrato {

    private Conta conta;

    private List<Movimentacao> movimentacoes;

    public Extrato() {

        movimentacoes = new ArrayList<>();

    }

    public Extrato(Conta conta) {

        this.conta = conta;
        this.movimentacoes = new ArrayList<>();

    }

    public Conta getConta() {
        return conta;
    }

    public List<Movimentacao> getMovimentacoes() {
        return movimentacoes;
    }

}