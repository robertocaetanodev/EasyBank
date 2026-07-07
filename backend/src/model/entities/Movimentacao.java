package model.entities;

import model.enums.TipoMovimentacao;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {

    private Long id;
    private TipoMovimentacao tipo;
    private double valor;
    private LocalDateTime dataHora;
    private String descricao;

    public Movimentacao() {
    }

    public Movimentacao(Long id,
                        TipoMovimentacao tipo,
                        double valor,
                        String descricao) {

        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();

    }

    public Long getId() {
        return id;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return """
                --------------------------------------
                ID.........: %d
                Tipo.......: %s
                Valor......: R$ %.2f
                Data.......: %s
                Descrição..: %s
                --------------------------------------
                """.formatted(
                id,
                tipo,
                valor,
                dataHora.format(formatter),
                descricao);

    }

}