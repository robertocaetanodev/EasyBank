package model.entities;

import model.enums.StatusCartao;

import java.time.LocalDate;

public class CartaoCredito extends Cartao {

    private double limite;

    public CartaoCredito() {
    }

    public CartaoCredito(String numero,
                         String titular,
                         LocalDate validade,
                         String cvv,
                         StatusCartao status,
                         double limite) {

        super(numero,
                titular,
                validade,
                cvv,
                status);

        this.limite = limite;

    }

    public double getLimite() {
        return limite;
    }

}