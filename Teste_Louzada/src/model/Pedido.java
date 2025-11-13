package model;

import java.util.Objects;

public class Pedido {

    private int numeroPedido;
    private Cliente cliente;
    private String sabor;
    private String tamanho;
    private double valor;
    private int tempoPreparoEstimado;

    public Pedido(int numeroPedido, Cliente cliente, String sabor, String tamanho, double valor, int tempoPreparoEstimado) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.valor = valor;
        this.tempoPreparoEstimado = tempoPreparoEstimado;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getSabor() {
        return sabor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public double getValor() {
        return valor;
    }

    public int getTempoPreparoEstimado() {
        return tempoPreparoEstimado;
    }

    @Override
    public String toString() {
        return String.format(
            "Pedido [Nº: %d, Cliente: %s, Sabor: %s, Tam: %s, Valor: R$%.2f, Preparo: %d min]",
            numeroPedido, cliente.getNome(), sabor, tamanho, valor, tempoPreparoEstimado
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return numeroPedido == pedido.numeroPedido;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroPedido);
    }
}