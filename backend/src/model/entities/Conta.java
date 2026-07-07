package model.entities;

import model.enums.StatusConta;
import model.enums.TipoConta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta {

    private Integer numero;
    private Cliente cliente;
    private Agencia agencia;
    private double saldo;
    private TipoConta tipoConta;
    private StatusConta statusConta;
    private LocalDateTime dataAbertura;
    private List<Movimentacao> movimentacoes;

    public Conta() {
        this.movimentacoes = new ArrayList<>();
        this.dataAbertura = LocalDateTime.now();
        this.statusConta = StatusConta.ATIVA;
    }

    public Conta(Integer numero,
                 Cliente cliente,
                 Agencia agencia,
                 double saldo,
                 TipoConta tipoConta) {

        this.numero = numero;
        this.cliente = cliente;
        this.agencia = agencia;
        this.saldo = saldo;
        this.tipoConta = tipoConta;
        this.statusConta = StatusConta.ATIVA;
        this.dataAbertura = LocalDateTime.now();
        this.movimentacoes = new ArrayList<>();
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public TipoConta getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(TipoConta tipoConta) {
        this.tipoConta = tipoConta;
    }

    public StatusConta getStatusConta() {
        return statusConta;
    }

    public void setStatusConta(StatusConta statusConta) {
        this.statusConta = statusConta;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public List<Movimentacao> getMovimentacoes() {
        return movimentacoes;
    }

    @Override
    public String toString() {
        return """
                ================================
                Conta........: %d
                Cliente......: %s
                Agência......: %d
                Tipo.........: %s
                Status.......: %s
                Saldo........: R$ %.2f
                ================================
                """.formatted(
                numero,
                cliente.getNome(),
                agencia.getNumero(),
                tipoConta,
                statusConta,
                saldo
        );
    }
}