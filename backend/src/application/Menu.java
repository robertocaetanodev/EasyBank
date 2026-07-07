package application;

import config.AppContext;
import model.entities.*;
import model.enums.Sexo;

import java.time.LocalDate;
import java.util.Scanner;

public class Menu {

    private final Scanner sc = new Scanner(System.in);
    private final AppContext context = new AppContext();

    public void iniciar() {

        int opcao;

        do {

            exibirMenu();

            System.out.print("\nEscolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {

                case 1 -> menuClientes();

                case 2 -> menuBanco();

                case 3 -> menuAgencias();

                case 4 -> menuContas();

                case 5 -> System.out.println("\nDepósito - Em desenvolvimento");

                case 6 -> System.out.println("\nSaque - Em desenvolvimento");

                case 7 -> System.out.println("\nTransferência - Em desenvolvimento");

                case 8 -> System.out.println("\nPIX - Em desenvolvimento");

                case 9 -> System.out.println("\nExtrato - Em desenvolvimento");

                case 10 -> System.out.println("\nFuncionários - Em desenvolvimento");

                case 0 -> System.out.println("\nSistema encerrado.");

                default -> System.out.println("\nOpção inválida.");

            }

        } while (opcao != 0);

    }

    private void exibirMenu() {

        System.out.println("\n======================================");
        System.out.println("        JAVA MASTER SYSTEM");
        System.out.println("======================================");
        System.out.println("1 - Clientes");
        System.out.println("2 - Bancos");
        System.out.println("3 - Agências");
        System.out.println("4 - Contas");
        System.out.println("5 - Depósito");
        System.out.println("6 - Saque");
        System.out.println("7 - Transferência");
        System.out.println("8 - PIX");
        System.out.println("9 - Extrato");
        System.out.println("10 - Funcionários");
        System.out.println("0 - Sair");
        System.out.println("======================================");

    }

    // ============================
    // CLIENTES
    // ============================

    private void menuClientes() {

        int opcao;

        do {

            System.out.println("\n========== CLIENTES ==========");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Buscar");
            System.out.println("3 - Listar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");

            System.out.print("Escolha: ");
            opcao = lerInteiro();

            switch (opcao) {

                case 1 -> cadastrarCliente();

                case 2 -> buscarCliente();

                case 3 -> listarClientes();

                case 4 -> removerCliente();

                case 0 -> { }

                default -> System.out.println("Opção inválida.");

            }

        } while (opcao != 0);

    }

    private void cadastrarCliente() {

        try {

            System.out.println("\n===== CADASTRO DE CLIENTE =====");

            System.out.print("ID: ");
            Long id = sc.nextLong();
            sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Sexo (MASCULINO/FEMININO): ");
            Sexo sexo = Sexo.valueOf(sc.nextLine().toUpperCase());

            System.out.print("Nascimento (AAAA-MM-DD): ");
            LocalDate nascimento = LocalDate.parse(sc.nextLine());

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("CEP: ");
            String cep = sc.nextLine();

            System.out.print("Logradouro: ");
            String logradouro = sc.nextLine();

            System.out.print("Número: ");
            String numero = sc.nextLine();

            System.out.print("Complemento: ");
            String complemento = sc.nextLine();

            System.out.print("Bairro: ");
            String bairro = sc.nextLine();

            System.out.print("Cidade: ");
            String cidade = sc.nextLine();

            System.out.print("Estado: ");
            String estado = sc.nextLine();

            System.out.print("Renda Mensal: ");
            Double renda = sc.nextDouble();
            sc.nextLine();

            Endereco endereco = new Endereco(
                    cep,
                    logradouro,
                    numero,
                    complemento,
                    bairro,
                    cidade,
                    estado
            );

            Cliente cliente = new Cliente(
                    id,
                    nome,
                    cpf,
                    sexo,
                    nascimento,
                    telefone,
                    email,
                    endereco,
                    renda
            );

            context.getClienteService().cadastrar(cliente);

            System.out.println("\nCliente cadastrado com sucesso!");

        } catch (Exception e) {

            System.out.println("\nErro: " + e.getMessage());

        }

    }

    private void buscarCliente() {

        System.out.print("\nCPF: ");
        String cpf = sc.nextLine();

        try {

            Cliente cliente = context.getClienteService().buscar(cpf);

            System.out.println(cliente);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    private void listarClientes() {

        for (Cliente cliente : context.getClienteService().listarTodos()) {

            System.out.println(cliente);
            System.out.println();

        }

    }

    private void removerCliente() {

        System.out.print("\nCPF: ");
        String cpf = sc.nextLine();

        try {

            context.getClienteService().remover(cpf);

            System.out.println("Cliente removido.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // ============================
    // BANCOS
    // ============================

    private void menuBanco() {

        int opcao;

        do {

            System.out.println("\n========== BANCOS ==========");
            System.out.println("1 - Cadastrar Banco");
            System.out.println("2 - Buscar Banco");
            System.out.println("3 - Listar Bancos");
            System.out.println("0 - Voltar");

            System.out.print("Escolha: ");
            opcao = lerInteiro();

            switch (opcao) {

                case 1 -> cadastrarBanco();

                case 2 -> buscarBanco();

                case 3 -> listarBancos();

                case 0 -> { }

                default -> System.out.println("Opção inválida.");

            }

        } while (opcao != 0);

    }

    private void cadastrarBanco() {

        try {

            System.out.print("ID: ");
            Long id = sc.nextLong();
            sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Código: ");
            String codigo = sc.nextLine();

            Banco banco = new Banco(id, nome, codigo);

            context.getBancoService().cadastrar(banco);

            System.out.println("\nBanco cadastrado com sucesso!");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    private void buscarBanco() {

        System.out.print("Código: ");
        String codigo = sc.nextLine();

        try {

            Banco banco = context.getBancoService().buscar(codigo);

            System.out.println(banco);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    private void listarBancos() {

        for (Banco banco : context.getBancoService().listarTodos()) {

            System.out.println(banco);
            System.out.println();

        }

    }

    // ============================
    // AGÊNCIAS
    // ============================

    private void menuAgencias() {

        System.out.println("\n========== AGÊNCIAS ==========");
        System.out.println("Em desenvolvimento...");

    }

    // ============================
    // CONTAS
    // ============================

    private void menuContas() {

        System.out.println("\n========== CONTAS ==========");
        System.out.println("Em desenvolvimento...");

    }

    // ============================
    // MÉTODOS AUXILIARES
    // ============================

    private int lerInteiro() {

        while (!sc.hasNextInt()) {

            System.out.print("Digite um número válido: ");
            sc.next();

        }

        int numero = sc.nextInt();
        sc.nextLine();

        return numero;

    }

}