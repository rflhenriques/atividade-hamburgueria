package hamburgueria;

public class CaixaRestaurante {
    private static CaixaRestaurante instance = new CaixaRestaurante();
    private float faturamentoTotal = 0.0f;

    private CaixaRestaurante() {}

    public static CaixaRestaurante getInstance() {
        return instance;
    }

    public void registrarVenda(float valor) {
        this.faturamentoTotal += valor;
    }

    public float getFaturamentoTotal() {
        return faturamentoTotal;
    }

    public void reset() {
        this.faturamentoTotal = 0.0f;
    }
}
