package service;

import model.Cliente;
import model.Pedido;
import model.PedidoTempoPreparoComparator;
import java.util.*;

public class PizzariaService {

    private Set<String> saboresDisponiveis;
    private List<Pedido> pedidosAbertos;
    private Queue<Pedido> filaDeEntrega;
    private Queue<Pedido> filaPrioritaria;
    private Stack<Pedido> historicoCancelados;
    private Map<String, Integer> vendasPorSabor;
    
    private int proximoNumeroPedido = 101; 

    public PizzariaService() {
        this.saboresDisponiveis = new HashSet<>();
        this.pedidosAbertos = new ArrayList<>();
        this.filaDeEntrega = new LinkedList<>();
        this.historicoCancelados = new Stack<>();
        this.vendasPorSabor = new HashMap<>();
            
        this.filaPrioritaria = new PriorityQueue<>(new PedidoTempoPreparoComparator());
    }

    public boolean adicionarSabor(String sabor) {
        return saboresDisponiveis.add(sabor);
    }

    public boolean removerSabor(String sabor) {
        return saboresDisponiveis.remove(sabor);
    }

    public void listarSabores() {
        System.out.println("--- Sabores Disponíveis ---");
        if (saboresDisponiveis.isEmpty()) {
            System.out.println("Nenhum sabor cadastrado.");
            return;
        }
        saboresDisponiveis.forEach(sabor -> System.out.println("- " + sabor));
    }

    public boolean verificarSabor(String sabor) {
        return saboresDisponiveis.contains(sabor);
    }
    
    public Set<String> getSaboresDisponiveis() {
        return saboresDisponiveis;
    }

    private void adicionarPedido(Pedido pedido) {
        pedidosAbertos.add(pedido);
    }

    public void listarPedidosAbertos() {
        System.out.println("--- Pedidos Abertos ---");
        if (pedidosAbertos.isEmpty()) {
            System.out.println("Nenhum pedido aberto.");
            return;
        }
        pedidosAbertos.forEach(System.out::println);
    }

    public Pedido buscarPedidoPorNumero(int numero) {
        for (Pedido p : pedidosAbertos) {
            if (p.getNumeroPedido() == numero) {
                return p;
            }
        }
        return null;
    }

    public void ordenarPedidosPorValor() {
        Collections.sort(pedidosAbertos, Comparator.comparingDouble(Pedido::getValor));
        System.out.println("Pedidos ordenados por valor (crescente).");
        listarPedidosAbertos();
    }

    public void ordenarPedidosPorCliente() {
        Collections.sort(pedidosAbertos, Comparator.comparing(p -> p.getCliente().getNome()));
        System.out.println("Pedidos ordenados por nome do cliente (A-Z).");
        listarPedidosAbertos();
    }
    
    private void adicionarParaEntrega(Pedido pedido) {
        filaDeEntrega.offer(pedido);
    }

    public Pedido processarProximaEntrega() {
        Pedido pedidoEntregue = filaDeEntrega.poll();
        if (pedidoEntregue != null) {
            System.out.println("Entregando: " + pedidoEntregue);
            registrarVenda(pedidoEntregue);
        } else {
            System.out.println("Fila de entrega vazia.");
        }
        return pedidoEntregue;
    }

    public Pedido consultarProximaEntrega() {
        return filaDeEntrega.peek();
    }

    public boolean filaEntregaVazia() {
        return filaDeEntrega.isEmpty();
    }
    
    private void adicionarPedidoPrioritario(Pedido pedido) {
        filaPrioritaria.offer(pedido);
    }

    public Pedido processarProximoPrioritario() {
        Pedido pedidoPrioritario = filaPrioritaria.poll();
        if (pedidoPrioritario != null) {
            System.out.println("Entregando PRIORITÁRIO: " + pedidoPrioritario);
            registrarVenda(pedidoPrioritario);
        } else {
            System.out.println("Fila prioritária vazia.");
        }
        return pedidoPrioritario;
    }
    
    public Pedido consultarProximoPrioritario() {
        return filaPrioritaria.peek();
    }
    
    public boolean cancelarPedido(int numeroPedido) {
        Pedido pedido = buscarPedidoPorNumero(numeroPedido);
        if (pedido != null) {
            pedidosAbertos.remove(pedido);
            historicoCancelados.push(pedido);
            System.out.println("Pedido " + numeroPedido + " cancelado e movido para o histórico.");
            return true;
        } else {
            System.out.println("Erro: Pedido " + numeroPedido + " não encontrado nos pedidos abertos.");
            return false;
        }
    }

    public Pedido recuperarUltimoCancelado() {
        if (historicoCancelados.isEmpty()) {
            System.out.println("Histórico de cancelamento vazio.");
            return null;
        }
        return historicoCancelados.pop();
    }

    public Pedido verUltimoCancelado() {
        if (historicoCancelados.isEmpty()) {
            System.out.println("Histórico de cancelamento vazio.");
            return null;
        }
        return historicoCancelados.peek();
    }
    
    private void registrarVenda(Pedido pedido) {
        String sabor = pedido.getSabor();
        int contagemAtual = vendasPorSabor.getOrDefault(sabor, 0);
        vendasPorSabor.put(sabor, contagemAtual + 1);
    }

    public void exibirRankingVendas() {
        System.out.println("--- Ranking de Vendas por Sabor ---");
        if (vendasPorSabor.isEmpty()) {
            System.out.println("Nenhuma venda registrada.");
            return;
        }
        
        List<Map.Entry<String, Integer>> listaRanking = new ArrayList<>(vendasPorSabor.entrySet());
        listaRanking.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        int pos = 1;
        for (Map.Entry<String, Integer> entry : listaRanking) {
            System.out.printf("%dº. %s: %d vendas%n", pos++, entry.getKey(), entry.getValue());
        }
    }

    public int consultarVendasPorSabor(String sabor) {
        return vendasPorSabor.getOrDefault(sabor, 0);
    }
    
    public Pedido novoPedido(String nomeCliente, String telefoneCliente, String sabor, String tamanho, double valor) {
        int tempoPreparo = new Random().nextInt(31) + 15;
        Cliente cliente = new Cliente(nomeCliente, telefoneCliente);
        
        Pedido p = new Pedido(this.proximoNumeroPedido, cliente, sabor, tamanho, valor, tempoPreparo);
        this.adicionarPedido(p);
        
        System.out.println(">>> Pedido adicionado com sucesso: " + p);
        
        this.proximoNumeroPedido++;
        return p;
    }

    public boolean moverPedidoParaEntrega(int numeroPedido) {
        Pedido p = this.buscarPedidoPorNumero(numeroPedido);
        if (p != null) {
            pedidosAbertos.remove(p);
        	adicionarParaEntrega(p);
            System.out.println("Pedido " + numeroPedido + " movido para a fila de entrega.");
            return true;
        }
        System.out.println("Erro: Pedido " + numeroPedido + " não encontrado nos pedidos abertos.");
        return false;
    }
    
    public boolean moverPedidoParaFilaPrioritaria(int numeroPedido) {
        Pedido p = this.buscarPedidoPorNumero(numeroPedido);
        if (p != null) {
            pedidosAbertos.remove(p);
            adicionarPedidoPrioritario(p);
            System.out.println("Pedido " + numeroPedido + " movido para a fila prioritária (VIP).");
            return true;
        }
        System.out.println("Erro: Pedido " + numeroPedido + " não encontrado nos pedidos abertos.");
        return false;
    }
}