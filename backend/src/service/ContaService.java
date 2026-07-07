package service;

import model.entities.Conta;
import model.entities.Movimentacao;
import model.enums.StatusConta;
import model.enums.TipoMovimentacao;
import model.exceptions.ContaBloqueadaException;
import model.exceptions.ContaNaoEncontradaException;
import model.exceptions.SaldoInsuficienteException;
import model.exceptions.ValorInvalidoException;
import repository.ContaRepository;
import repository.MovimentacaoRepository;

public class ContaService {

    private final ContaRepository contaRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public ContaService(ContaRepository contaRepository,
                        MovimentacaoRepository movimentacaoRepository) {

        this.contaRepository = contaRepository;
        this.movimentacaoRepository = movimentacaoRepository;

    }

    public void abrirConta(Conta conta){

        if(contaRepository.existe(conta.getNumero())){
            throw new IllegalArgumentException("Conta já cadastrada.");
        }

        contaRepository.salvar(conta);

    }

    public Conta buscarConta(Integer numero){

        Conta conta = contaRepository.buscar(numero);

        if(conta == null){
            throw new ContaNaoEncontradaException("Conta não encontrada.");
        }

        return conta;

    }

    public void depositar(Integer numeroConta,double valor){

        Conta conta = buscarConta(numeroConta);

        verificarStatus(conta);

        validarValor(valor);

        conta.setSaldo(conta.getSaldo() + valor);

        registrarMovimentacao(
                TipoMovimentacao.DEPOSITO,
                valor,
                "Depósito realizado.",
                conta
        );

    }

    public void sacar(Integer numeroConta,double valor){

        Conta conta = buscarConta(numeroConta);

        verificarStatus(conta);

        validarValor(valor);

        if(conta.getSaldo() < valor){
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }

        conta.setSaldo(conta.getSaldo() - valor);

        registrarMovimentacao(
                TipoMovimentacao.SAQUE,
                valor,
                "Saque realizado.",
                conta
        );

    }

    public void transferir(Integer origem,
                           Integer destino,
                           double valor){

        Conta contaOrigem = buscarConta(origem);

        Conta contaDestino = buscarConta(destino);

        verificarStatus(contaOrigem);
        verificarStatus(contaDestino);

        validarValor(valor);

        if(contaOrigem.getSaldo() < valor){
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo() - valor);

        contaDestino.setSaldo(contaDestino.getSaldo() + valor);

        registrarMovimentacao(
                TipoMovimentacao.TRANSFERENCIA,
                valor,
                "Transferência enviada.",
                contaOrigem
        );

        registrarMovimentacao(
                TipoMovimentacao.TRANSFERENCIA,
                valor,
                "Transferência recebida.",
                contaDestino
        );

    }

    public void bloquearConta(Integer numero){

        Conta conta = buscarConta(numero);

        conta.setStatusConta(StatusConta.BLOQUEADA);

    }

    public void desbloquearConta(Integer numero){

        Conta conta = buscarConta(numero);

        conta.setStatusConta(StatusConta.ATIVA);

    }

    public void encerrarConta(Integer numero){

        Conta conta = buscarConta(numero);

        if(conta.getSaldo() != 0){
            throw new IllegalStateException(
                    "A conta precisa estar com saldo zerado."
            );
        }

        conta.setStatusConta(StatusConta.ENCERRADA);

    }

    public double consultarSaldo(Integer numero){

        return buscarConta(numero).getSaldo();

    }

    private void registrarMovimentacao(TipoMovimentacao tipo,
                                       double valor,
                                       String descricao,
                                       Conta conta){

        Movimentacao movimentacao = new Movimentacao(

                System.currentTimeMillis(),
                tipo,
                valor,
                descricao

        );

        conta.getMovimentacoes().add(movimentacao);

        movimentacaoRepository.salvar(movimentacao);

    }

    private void verificarStatus(Conta conta){

        if(conta.getStatusConta() != StatusConta.ATIVA){

            throw new ContaBloqueadaException(
                    "A conta não está ativa."
            );

        }

    }

    private void validarValor(double valor){

        if(valor <=0){
            throw new ValorInvalidoException(
                    "Valor inválido."
            );
        }

    }

}