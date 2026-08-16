package neobanca;

public class SeguroVida {
    private final String poliza;
    private final double cobertura;

    public SeguroVida(String poliza, double cobertura) {
        if (cobertura <= 0) throw new IllegalArgumentException("La cobertura debe ser positiva.");
        this.poliza = poliza;
        this.cobertura = cobertura;
    }

    public String getPoliza() { return poliza; }
    public double getCobertura() { return cobertura; }
}
