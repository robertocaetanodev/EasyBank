package model.entities;

import model.enums.TipoConta;

public class ContaCorrente extends Conta {

    private double limiteChequeEspecial;

    public ContaCorrente() {
    }

    public ContaCorrente(Integer numero,
                         Cliente cliente,
                         Agencia agencia,
                         double saldo,
                         double limiteChequeEspecial) {

        super(
                numero,
                cliente,
                agencia,
                saldo,
                TipoConta.CORRENTE
        );

        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nLimite Cheque Especial: R$ %.2f".formatted(limiteChequeEspecial);
    }
}