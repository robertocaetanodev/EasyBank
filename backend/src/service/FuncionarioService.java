package service;

import model.entities.Funcionario;
import repository.FuncionarioRepository;

import java.util.Collection;

public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Funcionario funcionario) {
        repository.salvar(funcionario);
    }

    public Funcionario buscar(String cpf) {
        return repository.buscar(cpf);
    }

    public Collection<Funcionario> listarTodos() {
        return repository.listarTodos();
    }

    public void remover(String cpf) {
        repository.remover(cpf);
    }

}