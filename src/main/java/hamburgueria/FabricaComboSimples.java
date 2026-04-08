package hamburgueria;

public class FabricaComboSimples implements FabricaCombo {
    public ItemPedido criarHamburguer() {
        return new Hamburguer(new TamanhoNormal());
    }
    public ItemPedido criarBebida() {
        return new Bebida(new TamanhoNormal());
    }
}
