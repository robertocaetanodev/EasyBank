package config;

import repository.*;
import service.*;

public class AppContext {

    // Repositories
    private final ClienteRepository clienteRepository;
    private final BancoRepository bancoRepository;
    private final AgenciaRepository agenciaRepository;
    private final ContaRepository contaRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    // Services
    private final ClienteService clienteService;
    private final BancoService bancoService;
    private final AgenciaService agenciaService;
    private final ContaService contaService;
    private final FuncionarioService funcionarioService;
    private final PixService pixService;
    private final ExtratoService extratoService;

    public AppContext() {

        // Repositories
        clienteRepository = new ClienteRepository();
        bancoRepository = new BancoRepository();
        agenciaRepository = new AgenciaRepository();
        contaRepository = new ContaRepository();
        funcionarioRepository = new FuncionarioRepository();
        movimentacaoRepository = new MovimentacaoRepository();

        // Services
        clienteService = new ClienteService(clienteRepository);
        bancoService = new BancoService(bancoRepository);
        agenciaService = new AgenciaService(agenciaRepository);
        contaService = new ContaService(
                contaRepository,
                movimentacaoRepository
        );
        funcionarioService = new FuncionarioService(funcionarioRepository);
        pixService = new PixService(
                contaRepository,
                contaService
        );
        extratoService = new ExtratoService();
    }

    public ClienteService getClienteService() {
        return clienteService;
    }

    public BancoService getBancoService() {
        return bancoService;
    }

    public AgenciaService getAgenciaService() {
        return agenciaService;
    }

    public ContaService getContaService() {
        return contaService;
    }

    public FuncionarioService getFuncionarioService() {
        return funcionarioService;
    }

    public PixService getPixService() {
        return pixService;
    }

    public ExtratoService getExtratoService() {
        return extratoService;
    }
}