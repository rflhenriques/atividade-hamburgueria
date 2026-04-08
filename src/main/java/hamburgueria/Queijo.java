package hamburgueria;

public class Queijo extends AdicionalDecorator {
    public Queijo(ItemPedido item) { super(item); }
    public float getPreco() { return itemDecorado.getPreco() + 3.0f; }
    public String getDescricao() { return itemDecorado.getDescricao() + " + Queijo"; }
}
