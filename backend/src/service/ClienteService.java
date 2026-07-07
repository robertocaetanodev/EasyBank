package service;

import model.entities.Cliente;
import model.exceptions.ClienteNaoEncontradoException;
import repository.ClienteRepository;

import java.util.Collection;

public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Cliente cliente) {

        if (repository.existe(cliente.getCpf())) {
            throw new IllegalArgumentException("Cliente já cadastrado.");
        }

        repository.salvar(cliente);
    }

    public Cliente buscar(String cpf) {

        Cliente cliente = repository.buscarPorCpf(cpf);

        if (cliente == null) {
            throw new ClienteNaoEncontradoException("Cliente não encontrado.");
        }

        return cliente;
    }

    public void atualizar(Cliente cliente) {

        if (!repository.existe(cliente.getCpf())) {
            throw new ClienteNaoEncontradoException("Cliente não encontrado.");
        }

        repository.salvar(cliente);
    }

    public void remover(String cpf) {

        buscar(cpf);

        repository.remover(cpf);
    }

    public Collection<Cliente> listarTodos() {
        return repository.listarTodos();
    }

    public int quantidadeClientes() {
        return repository.quantidade();
    }

}