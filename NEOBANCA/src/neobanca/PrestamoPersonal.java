package neobanca;

public class PrestamoPersonal extends ProductoFinanciero {
    private final int numeroCuotas;
    private final SeguroVida seguroVida;

    public PrestamoPersonal(String numero, double monto, int numeroCuotas, SeguroVida seguroVida) {
        super(numero, monto);
        if (monto <= 0) throw new IllegalArgumentException("El monto debe ser positivo.");
        if (numeroCuotas <= 0) throw new IllegalArgumentException("Las cuotas deben ser positivas.");
        if (seguroVida == null) throw new IllegalArgumentException("El seguro de vida es obligatorio.");
        if (seguroVida.getCobertura() < monto) {
            throw new IllegalArgumentException("El seguro de vida debe cubrir el monto del préstamo.");
        }
        this.numeroCuotas = numeroCuotas;
        this.seguroVida = seguroVida;
    }

    public int getNumeroCuotas() { return numeroCuotas; }
    public SeguroVida getSeguroVida() { return seguroVida; }
}
