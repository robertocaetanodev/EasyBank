package service;

import model.entities.Banco;
import repository.BancoRepository;

import java.util.Collection;

public class BancoService {

    private final BancoRepository repository;

    public BancoService(BancoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Banco banco) {

        if (repository.existe(banco.getCodigo())) {
            throw new IllegalArgumentException("Banco já cadastrado.");
        }

        repository.salvar(banco);

    }

    public Banco buscar(String codigo) {

        Banco banco = repository.buscar(codigo);

        if (banco == null) {
            throw new IllegalArgumentException("Banco não encontrado.");
        }

        return banco;

    }

    public Collection<Banco> listarTodos() {
        return repository.listarTodos();
    }

    public void remover(String codigo) {

        Banco banco = buscar(codigo);

        repository.remover(banco.getCodigo());

    }

    public int quantidadeBancos() {
        return repository.quantidade();
    }

}