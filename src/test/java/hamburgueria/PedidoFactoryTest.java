package hamburgueria;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoFactoryTest {

    @Test
    void deveCriarPedidoBalcaoSemTaxa() {
        PedidoFactory factory = new PedidoBalcaoFactory();
        Pedido pedido = factory.criarPedido();
        
        assertTrue(pedido instanceof PedidoBalcao);
        
        pedido.adicionarItem(new Hamburguer(new TamanhoNormal()));
        assertEquals(20.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveCriarPedidoDeliveryComTaxa() {
        PedidoFactory factory = new PedidoDeliveryFactory();
        Pedido pedido = factory.criarPedido();
        
        assertTrue(pedido instanceof PedidoDelivery);
        
        pedido.adicionarItem(new Hamburguer(new TamanhoNormal()));
        assertEquals(27.0f, pedido.calcularTotal(), 0.01f);
    }
}
