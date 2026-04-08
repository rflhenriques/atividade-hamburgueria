package hamburgueria;

public abstract class AdicionalDecorator implements ItemPedido {
    protected ItemPedido itemDecorado;

    public AdicionalDecorator(ItemPedido item) {
        this.itemDecorado = item;
    }
}
