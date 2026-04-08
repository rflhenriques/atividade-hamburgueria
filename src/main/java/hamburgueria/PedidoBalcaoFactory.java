package hamburgueria;

public class PedidoBalcaoFactory implements PedidoFactory {
    @Override
    public Pedido criarPedido() {
        return new PedidoBalcao();
    }
}
