package hamburgueria;

public class Bacon extends AdicionalDecorator {
    public Bacon(ItemPedido item) { super(item); }
    public float getPreco() { return itemDecorado.getPreco() + 5.0f; }
    public String getDescricao() { return itemDecorado.getDescricao() + " + Bacon"; }
}
