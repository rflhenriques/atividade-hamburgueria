package hamburgueria;

public class PedidoDeliveryFactory implements PedidoFactory {
    @Override
    public Pedido criarPedido() {
        return new PedidoDelivery();
    }
}
