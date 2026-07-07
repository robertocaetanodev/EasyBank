package model.entities;

import model.enums.TipoConta;

public class ContaPoupanca extends Conta {

    private double taxaRendimento;

    public ContaPoupanca() {
    }

    public ContaPoupanca(Integer numero,
                         Cliente cliente,
                         Agencia agencia,
                         double saldo,
                         double taxaRendimento) {

        super(
                numero,
                cliente,
                agencia,
                saldo,
                TipoConta.POUPANCA
        );

        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTaxa de Rendimento: %.2f%%".formatted(taxaRendimento);
    }
}