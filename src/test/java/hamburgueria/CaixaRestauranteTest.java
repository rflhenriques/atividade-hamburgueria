package hamburgueria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CaixaRestauranteTest {

    @BeforeEach
    void setup() {
        CaixaRestaurante.getInstance().reset();
    }

    @Test
    void deveGarantirInstanciaUnicaDoCaixa() {
        CaixaRestaurante caixa1 = CaixaRestaurante.getInstance();
        CaixaRestaurante caixa2 = CaixaRestaurante.getInstance();
        
        assertSame(caixa1, caixa2);
    }

    @Test
    void deveAcumularFaturamentoCorretamente() {
        CaixaRestaurante caixa = CaixaRestaurante.getInstance();
        
        caixa.registrarVenda(50.0f);
        caixa.registrarVenda(25.5f);
        
        assertEquals(75.5f, caixa.getFaturamentoTotal(), 0.01f);
    }
}
