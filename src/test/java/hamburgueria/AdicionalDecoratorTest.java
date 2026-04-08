package hamburgueria;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdicionalDecoratorTest {

    @Test
    void deveRetornarPrecoEDescricaoLancheComBacon() {
        ItemPedido lanche = new Hamburguer(new TamanhoNormal());
        lanche = new Bacon(lanche);

        assertEquals(25.0f, lanche.getPreco(), 0.01f);
        assertEquals("Hambúrguer de Carne (Normal) + Bacon", lanche.getDescricao());
    }

    @Test
    void deveRetornarPrecoEDescricaoLancheComQueijo() {
        ItemPedido lanche = new Hamburguer(new TamanhoNormal());
        lanche = new Queijo(lanche);

        assertEquals(23.0f, lanche.getPreco(), 0.01f);
        assertEquals("Hambúrguer de Carne (Normal) + Queijo", lanche.getDescricao());
    }

    @Test
    void deveRetornarPrecoEDescricaoLancheComBaconEQueijo() {
        ItemPedido lanche = new Hamburguer(new TamanhoNormal());
        lanche = new Queijo(lanche);
        lanche = new Bacon(lanche);

        assertEquals(28.0f, lanche.getPreco(), 0.01f);
        assertEquals("Hambúrguer de Carne (Normal) + Queijo + Bacon", lanche.getDescricao());
    }
}
