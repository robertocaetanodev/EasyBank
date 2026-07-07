package model.interfaces;

import model.entities.Conta;

public interface OperacoesBancarias {

    void depositar(double valor);

    void sacar(double valor);

    void transferir(Conta destino, double valor);

}