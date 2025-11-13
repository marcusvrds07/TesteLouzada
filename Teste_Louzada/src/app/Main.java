package app;

import model.Pedido;
import service.PizzariaService;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static PizzariaService sistema = new PizzariaService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();
            
            switch (opcao) {
                case 1: menuSabores(); break;
                case 2: menuPedidosAbertos(); break;
                case 3: menuFilaEntrega(); break;
                case 4: menuFilaPrioritaria(); break;
                case 5: menuCancelados(); break;
                case 6: menuVendas(); break;
                case 0: System.out.println("Obrigado por usar a Pizzaria Java Delícia! 🍕"); break;
                default: System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        
        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- 🍕 PIZZARIA JAVA DELÍCIA 🍕 ---");
        System.out.println("1. Gerenciar Sabores");
        System.out.println("2. Gerenciar Pedidos");
        System.out.println("3. Gerenciar Fila de Entrega (Normal)");
        System.out.println("4. Gerenciar Fila de Entrega (Prioritária)");
        System.out.println("5. Gerenciar Pedidos Cancelados");
        System.out.println("6. Ver Relatório de Vendas");
        System.out.println("0. Sair do Sistema");
        System.out.print("Escolha uma opção: ");
    }

    private static void menuSabores() {
        int opcao;
        do {
            System.out.println("\n--- Menu de Sabores ---");
            System.out.println("1. Adicionar Sabor");
            System.out.println("2. Remover Sabor");
            System.out.println("3. Listar Sabores");
            System.out.println("4. Verificar Sabor");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            String sabor;
            switch(opcao) {
                case 1:
                    System.out.print("Digite o nome do sabor para adicionar: ");
                    sabor = scanner.nextLine();
                    if (sistema.adicionarSabor(sabor)) {
                        System.out.println("Sabor '" + sabor + "' adicionado com sucesso!");
                    } else {
                        System.out.println("Erro: Sabor '" + sabor + "' já existe.");
                    }
                    break;
                case 2:
                    System.out.print("Digite o nome do sabor para remover: ");
                    sabor = scanner.nextLine();
                    if (sistema.removerSabor(sabor)) {
                        System.out.println("Sabor '" + sabor + "' removido com sucesso!");
                    } else {
                        System.out.println("Erro: Sabor '" + sabor + "' não encontrado.");
                    }
                    break;
                case 3:
                    sistema.listarSabores();
                    break;
                case 4:
                    System.out.print("Digite o nome do sabor para verificar: ");
                    sabor = scanner.nextLine();
                    if (sistema.verificarSabor(sabor)) {
                        System.out.println("O sabor '" + sabor + "' ESTÁ disponível.");
                    } else {
                        System.out.println("O sabor '" + sabor + "' NÃO está disponível.");
                    }
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
    
    private static void menuPedidosAbertos() {
        int opcao;
        do {
            System.out.println("\n--- Menu de Pedidos Abertos ---");
            System.out.println("1. Adicionar Novo Pedido");
            System.out.println("2. Listar Pedidos Abertos");
            System.out.println("3. Buscar Pedido por Número");
            System.out.println("4. Ordenar Pedidos por Valor");
            System.out.println("5. Ordenar Pedidos por Cliente");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            switch(opcao) {
                case 1:
                    adicionarNovoPedido();
                    break;
                case 2:
                    sistema.listarPedidosAbertos();
                    break;
                case 3:
                    System.out.print("Digite o número do pedido para buscar: ");
                    int num = lerOpcao();
                    Pedido p = sistema.buscarPedidoPorNumero(num);
                    if (p != null) {
                        System.out.println("Pedido encontrado: " + p);
                    } else {
                        System.out.println("Pedido " + num + " não encontrado nos pedidos abertos.");
                    }
                    break;
                case 4:
                    sistema.ordenarPedidosPorValor();
                    break;
                case 5:
                    sistema.ordenarPedidosPorCliente();
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void menuFilaEntrega() {
        int opcao;
        do {
            System.out.println("\n--- Menu Fila de Entrega (Normal) ---");
            System.out.println("1. Enviar Pedido Aberto para Entrega");
            System.out.println("2. Processar (Entregar) Próximo Pedido");
            System.out.println("3. Consultar Próximo Pedido (Peek)");
            System.out.println("4. Verificar se a fila está vazia");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            switch(opcao) {
                case 1:
                    System.out.print("Digite o número do pedido (da lista de abertos) para enviar à entrega: ");
                    int num = lerOpcao();
                    sistema.moverPedidoParaEntrega(num);
                    break;
                case 2:
                    sistema.processarProximaEntrega();
                    break;
                case 3:
                    Pedido p = sistema.consultarProximaEntrega();
                    if (p != null) {
                        System.out.println("Próximo pedido na fila: " + p);
                    } else {
                        System.out.println("A fila de entrega está vazia.");
                    }
                    break;
                case 4:
                    System.out.println("A fila de entrega está vazia? " + sistema.filaEntregaVazia());
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
    
    private static void menuFilaPrioritaria() {
        int opcao;
         do {
            System.out.println("\n--- Menu Fila de Entrega (Prioritária/VIP) ---");
            System.out.println("1. Enviar Pedido Aberto para Entrega Prioritária");
            System.out.println("2. Processar (Entregar) Próximo Pedido Prioritário");
            System.out.println("3. Consultar Próximo Pedido Prioritário (Peek)");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            switch(opcao) {
                case 1:
                    System.out.print("Digite o número do pedido (da lista de abertos) para enviar à entrega VIP: ");
                    int num = lerOpcao();
                    sistema.moverPedidoParaFilaPrioritaria(num);
                    break;
                case 2:
                    sistema.processarProximoPrioritario();
                    break;
                case 3:
                     Pedido p = sistema.consultarProximoPrioritario();
                    if (p != null) {
                        System.out.println("Próximo pedido na fila VIP: " + p);
                    } else {
                        System.out.println("A fila prioritária está vazia.");
                    }
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void menuCancelados() {
         int opcao;
         do {
            System.out.println("\n--- Menu Pedidos Cancelados ---");
            System.out.println("1. Cancelar um Pedido (da lista de abertos)");
            System.out.println("2. Ver Último Pedido Cancelado (Peek)");
            System.out.println("3. Recuperar Último Pedido Cancelado (Pop)");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            switch(opcao) {
                case 1:
                    System.out.print("Digite o número do pedido (da lista de abertos) para cancelar: ");
                    int num = lerOpcao();
                    sistema.cancelarPedido(num);
                    break;
                case 2:
                    Pedido p = sistema.verUltimoCancelado();
                     if (p != null) {
                        System.out.println("Último pedido cancelado: " + p);
                    }
                    break;
                case 3:
                    Pedido pRecuperado = sistema.recuperarUltimoCancelado();
                    if (pRecuperado != null) {
                        System.out.println("Pedido recuperado: " + pRecuperado);
                    }
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
    
    private static void menuVendas() {
         int opcao;
         do {
            System.out.println("\n--- Menu Relatório de Vendas ---");
            System.out.println("1. Exibir Ranking de Vendas por Sabor");
            System.out.println("2. Consultar Total de Vendas de um Sabor");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            
            switch(opcao) {
                case 1:
                    sistema.exibirRankingVendas();
                    break;
                case 2:
                    System.out.print("Digite o sabor para consultar as vendas: ");
                    String sabor = scanner.nextLine();
                    int vendas = sistema.consultarVendasPorSabor(sabor);
                    System.out.println("O sabor '" + sabor + "' teve " + vendas + " vendas.");
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static int lerOpcao() {
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        } catch (InputMismatchException e) {
            System.out.println("Erro: Por favor, digite apenas números.");
            scanner.nextLine();
            return -1;
        }
    }
    
    private static void adicionarNovoPedido() {
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();
        
        System.out.print("Digite o telefone do cliente: ");
        String telefone = scanner.nextLine();
        
        String sabor;
        while (true) {
            System.out.println("\nSabores disponíveis:");
            sistema.listarSabores();
            System.out.print("Digite o sabor desejado: ");
            sabor = scanner.nextLine();
            
            if (sistema.verificarSabor(sabor)) {
                break;
            } else {
                System.out.println("--- ERRO: Sabor '" + sabor + "' não está cadastrado. Tente novamente. ---");
            }
        }
        
        String tamanho;
        while (true) {
            System.out.print("Digite o tamanho (P, M ou G): ");
            tamanho = scanner.nextLine().toUpperCase();
            
            if (tamanho.equals("P") || tamanho.equals("M") || tamanho.equals("G")) {
                break;
            } else {
                System.out.println("--- ERRO: Tamanho inválido. Digite apenas P, M ou G. ---");
            }
        }
        
        double valor = 0;
        while (valor <= 0) {
            System.out.print("Digite o valor (ex: 45,50): ");
            try {
                valor = scanner.nextDouble();
                scanner.nextLine();
                if (valor <= 0) System.out.println("O valor deve ser positivo.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um valor numérico (use vírgula para centavos).");
                scanner.nextLine();
            }
        }
        
        sistema.novoPedido(nome, telefone, sabor, tamanho, valor);
    }
}