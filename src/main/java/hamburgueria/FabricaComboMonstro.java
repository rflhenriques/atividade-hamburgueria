package hamburgueria;

public class FabricaComboMonstro implements FabricaCombo {
    public ItemPedido criarHamburguer() {
        ItemPedido lancheBase = new Hamburguer(new TamanhoGrande());
        lancheBase = new Queijo(lancheBase);
        lancheBase = new Bacon(lancheBase);
        return lancheBase;
    }
    public ItemPedido criarBebida() {
        return new Bebida(new TamanhoGrande());
    }
}
