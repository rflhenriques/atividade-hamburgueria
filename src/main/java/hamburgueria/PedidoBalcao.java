package hamburgueria;

public class PedidoBalcao extends Pedido {
    public float calcularTotal() {
        float total = 0;
        for (ItemPedido item : itens) total += item.getPreco();
        return total;
    }
}
