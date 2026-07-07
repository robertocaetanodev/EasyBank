package repository;

import model.entities.Agencia;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class AgenciaRepository {

    private final Map<Integer, Agencia> agencias;

    public AgenciaRepository() {
        agencias = new HashMap<>();
    }

    public void salvar(Agencia agencia) {
        agencias.put(agencia.getNumero(), agencia);
    }

    public Agencia buscar(Integer numero) {
        return agencias.get(numero);
    }

    public boolean existe(Integer numero) {
        return agencias.containsKey(numero);
    }

    public void remover(Integer numero) {
        agencias.remove(numero);
    }

    public Collection<Agencia> listarTodas() {
        return agencias.values();
    }

    public int quantidade() {
        return agencias.size();
    }

    public void limpar() {
        agencias.clear();
    }

}