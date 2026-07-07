package repository;

import model.entities.Banco;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class BancoRepository {

    private final Map<String, Banco> bancos;

    public BancoRepository() {
        bancos = new HashMap<>();
    }

    public void salvar(Banco banco) {
        bancos.put(banco.getCodigo(), banco);
    }

    public Banco buscar(String codigo) {
        return bancos.get(codigo);
    }

    public boolean existe(String codigo) {
        return bancos.containsKey(codigo);
    }

    public void remover(String codigo) {
        bancos.remove(codigo);
    }

    public Collection<Banco> listarTodos() {
        return bancos.values();
    }

    public int quantidade() {
        return bancos.size();
    }

    public void limpar() {
        bancos.clear();
    }

}