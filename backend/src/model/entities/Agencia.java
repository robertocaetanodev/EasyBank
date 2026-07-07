package model.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Agencia {

    private Integer numero;
    private String cidade;
    private Banco banco;
    private List<Conta> contas;

    public Agencia() {
        this.contas = new ArrayList<>();
    }

    public Agencia(Integer numero,
                   String cidade,
                   Banco banco) {

        this.numero = numero;
        this.cidade = cidade;
        this.banco = banco;
        this.contas = new ArrayList<>();
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {

        if (numero == null || numero <= 0) {
            throw new IllegalArgumentException("Número da agência inválido.");
        }

        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {

        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade inválida.");
        }

        this.cidade = cidade;
    }

    public Banco getBanco() {
        return banco;
    }

    public void setBanco(Banco banco) {
        this.banco = banco;
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void setContas(List<Conta> contas) {
        this.contas = contas;
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void removerConta(Conta conta) {
        contas.remove(conta);
    }

    @Override
    public String toString() {

        return """
                ==============================
                Agência........: %d
                Cidade.........: %s
                Banco..........: %s
                Contas.........: %d
                ==============================
                """.formatted(
                numero,
                cidade,
                banco != null ? banco.getNome() : "Não informado",
                contas.size()
        );

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Agencia agencia)) return false;
        return Objects.equals(numero, agencia.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

}