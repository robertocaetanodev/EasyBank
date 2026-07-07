package model.entities;

import model.enums.Sexo;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class Pessoa {

    private Long id;
    private String nome;
    private String cpf;
    private Sexo sexo;
    private LocalDate dataNascimento;
    private String telefone;
    private String email;
    private Endereco endereco;

    public Pessoa() {
    }

    public Pessoa(Long id,
                  String nome,
                  String cpf,
                  Sexo sexo,
                  LocalDate dataNascimento,
                  String telefone,
                  String email,
                  Endereco endereco) {

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public int calcularIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public boolean maiorDeIdade() {
        return calcularIdade() >= 18;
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
            throw new IllegalArgumentException("Nome inválido.");
        }

        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF inválido.");
        }

        this.cpf = cpf;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        this.email = email;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {

        return """
                ==============================
                ID.............: %d
                Nome...........: %s
                CPF............: %s
                Sexo...........: %s
                Idade..........: %d
                Telefone.......: %s
                Email..........: %s
                Endereço.......: %s
                ==============================
                """.formatted(
                id,
                nome,
                cpf,
                sexo,
                calcularIdade(),
                telefone,
                email,
                endereco
        );

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pessoa pessoa)) return false;
        return Objects.equals(cpf, pessoa.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

}