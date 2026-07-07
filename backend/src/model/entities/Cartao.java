package model.entities;

import model.enums.StatusCartao;

import java.time.LocalDate;

public abstract class Cartao {

    private String numero;
    private String titular;
    private LocalDate validade;
    private String cvv;
    private StatusCartao status;

    public Cartao() {
    }

    public Cartao(String numero,
                  String titular,
                  LocalDate validade,
                  String cvv,
                  StatusCartao status) {

        this.numero = numero;
        this.titular = titular;
        this.validade = validade;
        this.cvv = cvv;
        this.status = status;

    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public String getCvv() {
        return cvv;
    }

    public StatusCartao getStatus() {
        return status;
    }

}