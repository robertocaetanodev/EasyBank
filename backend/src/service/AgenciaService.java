package service;

import model.entities.Agencia;
import model.entities.Banco;
import repository.AgenciaRepository;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class AgenciaService {

    private final AgenciaRepository repository;

    public AgenciaService(AgenciaRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Agencia agencia) {

        if (repository.existe(agencia.getNumero())) {
            throw new IllegalArgumentException("Agência já cadastrada.");
        }

        repository.salvar(agencia);

    }

    public Agencia buscar(Integer numero) {

        Agencia agencia = repository.buscar(numero);

        if (agencia == null) {
            throw new IllegalArgumentException("Agência não encontrada.");
        }

        return agencia;

    }

    public Collection<Agencia> listarTodas() {
        return repository.listarTodas();
    }

    public void remover(Integer numero) {

        Agencia agencia = buscar(numero);

        repository.remover(agencia.getNumero());

    }

    public List<Agencia> listarPorBanco(Banco banco) {

        return repository
                .listarTodas()
                .stream()
                .filter(a -> a.getBanco().equals(banco))
                .collect(Collectors.toList());

    }

    public int quantidadeAgencias() {
        return repository.quantidade();
    }

}