package neobanca;

/** Cuenta especializada para el programa de reforestación. */
public class CuentaReforestacion extends Cuenta implements ProductoSostenible {
    public CuentaReforestacion(String numero, double saldoInicial) {
        super(numero, saldoInicial);
    }

    @Override
    public String generarCertificadoEcologico() {
        return "CERTIFICADO ECOLOGICO - Cuenta de reforestación: " + getNumero();
    }
}
