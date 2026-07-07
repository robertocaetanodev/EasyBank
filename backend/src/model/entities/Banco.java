package model.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Banco {

    private Long id;
    private String nome;
    private String codigo;
    private List<Agencia> agencias;

    public Banco() {
        this.agencias = new ArrayList<>();
    }

    public Banco(Long id, String nome, String codigo) {
        this.id = id;
        this.nome = nome;
        this.codigo = codigo;
        this.agencias = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do banco inválido.");
        }

        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código do banco inválido.");
        }

        this.codigo = codigo;
    }

    public List<Agencia> getAgencias() {
        return agencias;
    }

    public void setAgencias(List<Agencia> agencias) {
        this.agencias = agencias;
    }

    public void adicionarAgencia(Agencia agencia) {
        agencias.add(agencia);
    }

    public void removerAgencia(Agencia agencia) {
        agencias.remove(agencia);
    }

    @Override
    public String toString() {

        return """
                ==============================
                Banco..........: %s
                Código.........: %s
                Agências.......: %d
                ==============================
                """.formatted(
                nome,
                codigo,
                agencias.size()
        );

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Banco banco)) return false;
        return Objects.equals(codigo, banco.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

}