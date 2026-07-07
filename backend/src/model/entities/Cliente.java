package model.entities;

import model.enums.Sexo;

import java.time.LocalDate;

/**
 * Representa um cliente do banco.
 */
public class Cliente extends Pessoa {

    private Double rendaMensal;

    public Cliente() {
    }

    public Cliente(Long id,
                   String nome,
                   String cpf,
                   Sexo sexo,
                   LocalDate dataNascimento,
                   String telefone,
                   String email,
                   Endereco endereco,
                   Double rendaMensal) {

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

        this.rendaMensal = rendaMensal;
    }

    public Double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(Double rendaMensal) {

        if (rendaMensal < 0) {
            throw new IllegalArgumentException("Renda inválida.");
        }

        this.rendaMensal = rendaMensal;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nRenda Mensal: R$ " + rendaMensal;
    }
}