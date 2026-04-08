package hamburgueria;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FabricaComboTest {

    @Test
    void deveCriarComboSimplesCorretamente() {
        FabricaCombo fabrica = new FabricaComboSimples();
        ItemPedido lanche = fabrica.criarHamburguer();
        ItemPedido bebida = fabrica.criarBebida();

        assertEquals("Hambúrguer de Carne (Normal)", lanche.getDescricao());
        assertEquals("Refrigerante (Normal)", bebida.getDescricao());
    }

    @Test
    void deveCriarComboMonstroCorretamente() {
        FabricaCombo fabrica = new FabricaComboMonstro();
        ItemPedido lanche = fabrica.criarHamburguer();
        ItemPedido bebida = fabrica.criarBebida();

        assertEquals("Hambúrguer de Carne (Grande) + Queijo + Bacon", lanche.getDescricao());
        assertEquals("Refrigerante (Grande)", bebida.getDescricao());
    }
}
