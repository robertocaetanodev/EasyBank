package service;

import model.entities.Conta;
import model.entities.Pix;
import repository.ContaRepository;

public class PixService {

    private final ContaRepository contaRepository;
    private final ContaService contaService;

    public PixService(ContaRepository contaRepository,
                      ContaService contaService) {

        this.contaRepository = contaRepository;
        this.contaService = contaService;

    }

    public Pix realizarPix(Integer contaOrigem,
                           Integer contaDestino,
                           double valor,
                           String chavePix) {

        Conta origem = contaRepository.buscar(contaOrigem);

        Conta destino = contaRepository.buscar(contaDestino);

        if (origem == null) {
            throw new IllegalArgumentException("Conta de origem não encontrada.");
        }

        if (destino == null) {
            throw new IllegalArgumentException("Conta de destino não encontrada.");
        }

        contaService.transferir(
                contaOrigem,
                contaDestino,
                valor
        );

        return new Pix(
                chavePix,
                origem,
                destino,
                valor
        );

    }

}