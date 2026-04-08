package hamburgueria;

import java.util.ArrayList;
import java.util.List;

public abstract class Pedido {
    protected List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public abstract float calcularTotal();

    public void finalizarPedido() {
        CaixaRestaurante.getInstance().registrarVenda(this.calcularTotal());
    }
}
