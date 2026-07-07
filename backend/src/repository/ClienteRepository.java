package repository;

import model.entities.Cliente;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ClienteRepository {

    private final Map<String, Cliente> clientes;

    public ClienteRepository() {
        clientes = new HashMap<>();
    }

    public void salvar(Cliente cliente) {
        clientes.put(cliente.getCpf(), cliente);
    }

    public Cliente buscarPorCpf(String cpf) {
        return clientes.get(cpf);
    }

    public boolean existe(String cpf) {
        return clientes.containsKey(cpf);
    }

    public void remover(String cpf) {
        clientes.remove(cpf);
    }

    public Collection<Cliente> listarTodos() {
        return clientes.values();
    }

    public int quantidade() {
        return clientes.size();
    }

    public void limpar() {
        clientes.clear();
    }

}