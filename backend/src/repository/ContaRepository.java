package repository;

import model.entities.Conta;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ContaRepository {

    private final Map<Integer, Conta> contas;

    public ContaRepository() {
        contas = new HashMap<>();
    }

    public void salvar(Conta conta) {
        contas.put(conta.getNumero(), conta);
    }

    public Conta buscar(Integer numero) {
        return contas.get(numero);
    }

    public boolean existe(Integer numero) {
        return contas.containsKey(numero);
    }

    public void remover(Integer numero) {
        contas.remove(numero);
    }

    public Collection<Conta> listarTodas() {
        return contas.values();
    }

    public int quantidade() {
        return contas.size();
    }

    public void limpar() {
        contas.clear();
    }

}