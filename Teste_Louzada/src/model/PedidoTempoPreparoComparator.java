package model;

import java.util.Comparator;

public class PedidoTempoPreparoComparator implements Comparator<Pedido> {

    @Override
    public int compare(Pedido p1, Pedido p2) {
        return Integer.compare(p1.getTempoPreparoEstimado(), p2.getTempoPreparoEstimado());
    }
}