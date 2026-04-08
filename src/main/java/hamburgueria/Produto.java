package hamburgueria;

public abstract class Produto implements ItemPedido {
    protected float precoBase;
    protected String nomeBase;
    protected Tamanho tamanho;

    public Produto(float precoBase, String nomeBase, Tamanho tamanho) {
        this.precoBase = precoBase;
        this.nomeBase = nomeBase;
        this.tamanho = tamanho;
    }

    public float getPreco() {
        return this.precoBase * (1 + tamanho.getAumento());
    }

    public String getDescricao() {
        return this.nomeBase + " (" + tamanho.getNome() + ")";
    }
}
