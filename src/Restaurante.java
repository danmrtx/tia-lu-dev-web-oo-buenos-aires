// Arquivo: Restaurante.java (Versão Final Corrigida)
import java.util.ArrayList;
import java.util.Scanner;

public class Restaurante {

    // Listas para armazenar os dados do sistema
    static ArrayList<ItemCardapio> cardapio = new ArrayList<>();
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Pedido> pedidos = new ArrayList<>();
    static int proximoCodigoCliente = 1;

    // Método principal, onde o programa começa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem-vindo ao sistema de pedidos!");

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();

            try {
                opcao = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("ERRO: Por favor, digite um número válido para a opção.");
                opcao = -1; // Reseta a opção para não entrar em loop de erro
            }
            scanner.nextLine(); // ESSENCIAL: Limpa o "Enter" da leitura do número

            switch (opcao) {
                case 1: cadastrarItem(scanner); break;
                case 2: verCardapio(); break;
                case 3: cadastrarCliente(scanner); break;
                case 4: verClientes(); break;
                case 5: fazerPedido(scanner); break;
                case 6: verPedidos(); break;
                case 7: gerarRelatorioSimplificado(); break;
                case 8: gerarRelatorioDetalhado(); break;
                case 0: System.out.println("Saindo do sistema..."); break;
                default:
                    if(opcao != -1) System.out.println("Opção inválida.");
                    break;
            }
        }
        scanner.close();
    }

    // Mostra as opções do menu para o usuário
    public static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar item");
        System.out.println("2. Ver cardápio");
        System.out.println("3. Cadastrar cliente");
        System.out.println("4. Ver clientes");
        System.out.println("5. Fazer pedido");
        System.out.println("6. Ver histórico de pedidos");
        System.out.println("7. Gerar Relatório Simplificado de Vendas");
        System.out.println("8. Gerar Relatório Detalhado de Vendas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // Cadastra um novo item no cardápio
    public static void cadastrarItem(Scanner scanner) {
        System.out.print("Nome do item: ");
        String nome = scanner.nextLine();
        System.out.print("Preço do item: ");
        double preco;
        try {
            preco = scanner.nextDouble();
        } catch (Exception e) {
            System.out.println("ERRO: Preço inválido. O item não foi cadastrado.");
            scanner.nextLine(); // Limpa o buffer em caso de erro
            return;
        }
        scanner.nextLine(); // CORREÇÃO: Limpa o "Enter" após ler o número
        cardapio.add(new ItemCardapio(nome, preco));
        System.out.println(">>> Item cadastrado com sucesso!");
    }

    // Mostra todos os itens do cardápio
    public static void verCardapio() {
        System.out.println("\n--- Cardápio ---");
        if(cardapio.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }
        for (int i=0; i < cardapio.size(); i++) {
            ItemCardapio item = cardapio.get(i);
            System.out.println((i+1) + ". " + item.nome + " - R$ " + String.format("%.2f", item.preco));
        }
        System.out.println("----------------");
    }

    // Cadastra um novo cliente
    public static void cadastrarCliente(Scanner scanner) {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        clientes.add(new Cliente(proximoCodigoCliente, nome));
        System.out.println(">>> Cliente cadastrado com o código " + proximoCodigoCliente);
        proximoCodigoCliente++;
    }

    // Mostra todos os clientes cadastrados
    public static void verClientes() {
        System.out.println("\n--- Clientes ---");
        if(clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println("Cód: " + c.codigo + " - Nome: " + c.nome);
        }
        System.out.println("----------------");
    }

    // Inicia o processo de fazer um novo pedido
    public static void fazerPedido(Scanner scanner) {
        if (clientes.isEmpty() || cardapio.isEmpty()){
            System.out.println("ERRO: É preciso ter ao menos um cliente e um item cadastrados.");
            return;
        }

        System.out.println("Selecione o cliente (pelo código):");
        verClientes();
        int codCliente = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer

        Cliente clienteSelecionado = null;
        for (Cliente c : clientes) {
            if (c.codigo == codCliente) clienteSelecionado = c;
        }

        if (clienteSelecionado == null) {
            System.out.println("ERRO: Código de cliente não encontrado.");
            return;
        }

        Pedido novoPedido = new Pedido(clienteSelecionado);

        int itemEscolhido = -1;
        while (itemEscolhido != 0) {
            System.out.println("\nSelecione um item (pelo número) ou 0 para finalizar:");
            verCardapio();
            itemEscolhido = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            if (itemEscolhido > 0 && itemEscolhido <= cardapio.size()) {
                novoPedido.adicionarItem(cardapio.get(itemEscolhido - 1));
                System.out.println(">>> Item adicionado.");
            }
        }

        pedidos.add(novoPedido);
        System.out.println(">>> Pedido finalizado com sucesso!");
    }

    // Mostra o histórico de todos os pedidos feitos
    public static void verPedidos() {
        System.out.println("\n--- Histórico de Pedidos ---");
        if(pedidos.isEmpty()){
            System.out.println("Nenhum pedido foi realizado.");
            return;
        }
        for (Pedido p : pedidos) {
            p.mostrarResumo();
        }
        System.out.println("----------------------------");
    }

    // Gera um relatório simples com totais
    public static void gerarRelatorioSimplificado() {
        System.out.println("\n--- Relatório Simplificado de Vendas ---");
        int totalPedidos = pedidos.size();
        double faturamentoTotal = 0.0;
        for (Pedido p : pedidos) {
            faturamentoTotal += p.getValorTotal();
        }
        System.out.println("Total de Pedidos Realizados: " + totalPedidos);
        System.out.println("Faturamento Total: R$ " + String.format("%.2f", faturamentoTotal));
        System.out.println("----------------------------------------");
    }

    // Gera um relatório detalhado com todos os pedidos
    public static void gerarRelatorioDetalhado() {
        System.out.println("\n--- Relatório Detalhado de Vendas ---");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido foi realizado ainda.");
        } else {
            for (Pedido p : pedidos) {
                p.mostrarResumo();
            }
        }
        System.out.println("-------------------------------------");
    }
}