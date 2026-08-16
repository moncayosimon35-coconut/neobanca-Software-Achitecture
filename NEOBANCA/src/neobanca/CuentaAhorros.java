package neobanca;

public class CuentaAhorros extends Cuenta {
    private final double tasaInteresMensual;
    private final TalonarioRetiro talonario;

    public CuentaAhorros(String numero, double saldoInicial, double tasaInteresMensual,
                         TalonarioRetiro talonario) {
        super(numero, saldoInicial);
        if (tasaInteresMensual < 0) throw new IllegalArgumentException("La tasa no puede ser negativa.");
        if (talonario == null) throw new IllegalArgumentException("La cuenta de ahorros requiere talonario.");
        this.tasaInteresMensual = tasaInteresMensual;
        this.talonario = talonario;
    }

    public double getTasaInteresMensual() { return tasaInteresMensual; }
    public TalonarioRetiro getTalonario() { return talonario; }

    public double calcularInteresMensual() { return getSaldo() * tasaInteresMensual; }

    public void aplicarInteresMensual() {
        double interes = calcularInteresMensual();
        if (interes > 0) depositar(interes);
    }

    @Override
    public void cerrar(Banco banco) {
        if (!isActivo()) return;
        talonario.invalidar();
        super.cerrar(banco);
    }
}
