package hamburgueria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HamburgueriaIntegracaoTest {

    @BeforeEach
    void setup() {
        CaixaRestaurante.getInstance().reset();
    }

    @Test
    void deveExecutarSistemaUnificadoComSucesso() {
        PedidoFactory factoryDelivery = new PedidoDeliveryFactory();
        Pedido meuPedido = factoryDelivery.criarPedido();

        FabricaCombo fabrica = new FabricaComboMonstro();
        ItemPedido meuLanche = fabrica.criarHamburguer();
        ItemPedido minhaBebida = fabrica.criarBebida();

        assertEquals("Hambúrguer de Carne (Grande) + Queijo + Bacon", meuLanche.getDescricao());
        assertEquals(32.0f, meuLanche.getPreco(), 0.01f);

        assertEquals("Refrigerante (Grande)", minhaBebida.getDescricao());
        assertEquals(9.6f, minhaBebida.getPreco(), 0.01f);

        meuPedido.adicionarItem(meuLanche);
        meuPedido.adicionarItem(minhaBebida);

        assertEquals(48.6f, meuPedido.calcularTotal(), 0.01f);

        meuPedido.finalizarPedido();
        assertEquals(48.6f, CaixaRestaurante.getInstance().getFaturamentoTotal(), 0.01f);
    }
    
    @Test
    void devePermitirPedidoAvulsoNoBalcao() {
        PedidoFactory factoryBalcao = new PedidoBalcaoFactory();
        Pedido pedidoAvulso = factoryBalcao.criarPedido();
        
        ItemPedido lancheSimples = new Queijo(new Hamburguer(new TamanhoNormal()));
        pedidoAvulso.adicionarItem(lancheSimples);
        
        assertEquals(23.0f, pedidoAvulso.calcularTotal());
        
        pedidoAvulso.finalizarPedido();
        
        assertEquals(23.0f, CaixaRestaurante.getInstance().getFaturamentoTotal());
    }
}
