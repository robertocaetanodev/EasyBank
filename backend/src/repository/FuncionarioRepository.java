package repository;

import model.entities.Funcionario;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class FuncionarioRepository {

    private final Map<String, Funcionario> funcionarios = new HashMap<>();

    public void salvar(Funcionario funcionario) {
        funcionarios.put(funcionario.getCpf(), funcionario);
    }

    public Funcionario buscar(String cpf) {
        return funcionarios.get(cpf);
    }

    public Collection<Funcionario> listarTodos() {
        return funcionarios.values();
    }

    public void remover(String cpf) {
        funcionarios.remove(cpf);
    }

}