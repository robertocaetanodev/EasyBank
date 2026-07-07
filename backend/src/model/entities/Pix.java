package model.entities;

import java.time.LocalDateTime;

public class Pix {

    private String chave;
    private Conta origem;
    private Conta destino;
    private double valor;
    private LocalDateTime dataHora;

    public Pix() {
    }

    public Pix(String chave,
               Conta origem,
               Conta destino,
               double valor) {

        this.chave = chave;
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();

    }

    public String getChave() {
        return chave;
    }

    public Conta getOrigem() {
        return origem;
    }

    public Conta getDestino() {
        return destino;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

}