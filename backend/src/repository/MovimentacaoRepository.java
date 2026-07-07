package repository;

import model.entities.Movimentacao;

import java.util.ArrayList;
import java.util.List;

public class MovimentacaoRepository {

    private final List<Movimentacao> movimentacoes = new ArrayList<>();

    public void salvar(Movimentacao movimentacao) {
        movimentacoes.add(movimentacao);
    }

    public List<Movimentacao> listarTodas() {
        return movimentacoes;
    }

    public int quantidade() {
        return movimentacoes.size();
    }

}