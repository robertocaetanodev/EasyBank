package model.entities;

import model.enums.Sexo;

import java.time.LocalDate;

public class Funcionario extends Pessoa {

    private String cargo;
    private Double salario;

    public Funcionario() {
    }

    public Funcionario(Long id,
                       String nome,
                       String cpf,
                       Sexo sexo,
                       LocalDate dataNascimento,
                       String telefone,
                       String email,
                       Endereco endereco,
                       String cargo,
                       Double salario) {

        super(
                id,
                nome,
                cpf,
                sexo,
                dataNascimento,
                telefone,
                email,
                endereco
        );

        this.cargo = cargo;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {

        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("Cargo inválido.");
        }

        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {

        if (salario < 0) {
            throw new IllegalArgumentException("Salário inválido.");
        }

        this.salario = salario;
    }

    @Override
    public String toString() {

        return super.toString() +
                """
                
                Cargo..........: %s
                Salário........: R$ %.2f
                """.formatted(cargo, salario);

    }

}