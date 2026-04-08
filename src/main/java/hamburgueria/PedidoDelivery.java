package hamburgueria;

public class PedidoDelivery extends Pedido {
    public float calcularTotal() {
        float total = 0;
        for (ItemPedido item : itens) total += item.getPreco();
        return total + 7.0f;
    }
}
