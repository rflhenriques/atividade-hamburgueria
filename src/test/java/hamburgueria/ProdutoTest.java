package hamburgueria;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void deveRetornarPrecoHamburguerTamanhoNormal() {
        Produto hamburguer = new Hamburguer(new TamanhoNormal());
        assertEquals(20.0f, hamburguer.getPreco(), 0.01f);
        assertEquals("Hambúrguer de Carne (Normal)", hamburguer.getDescricao());
    }

    @Test
    void deveRetornarPrecoHamburguerTamanhoGrande() {
        Produto hamburguer = new Hamburguer(new TamanhoGrande());
        assertEquals(24.0f, hamburguer.getPreco(), 0.01f);
        assertEquals("Hambúrguer de Carne (Grande)", hamburguer.getDescricao());
    }

    @Test
    void deveRetornarPrecoBebidaTamanhoGrande() {
        Produto bebida = new Bebida(new TamanhoGrande());
        assertEquals(9.6f, bebida.getPreco(), 0.01f);
        assertEquals("Refrigerante (Grande)", bebida.getDescricao());
    }
}
