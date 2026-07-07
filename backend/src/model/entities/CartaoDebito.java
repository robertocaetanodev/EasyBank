package model.entities;

import model.enums.StatusCartao;

import java.time.LocalDate;

public class CartaoDebito extends Cartao {

    public CartaoDebito() {
    }

    public CartaoDebito(String numero,
                        String titular,
                        LocalDate validade,
                        String cvv,
                        StatusCartao status) {

        super(numero,
                titular,
                validade,
                cvv,
                status);

    }

}