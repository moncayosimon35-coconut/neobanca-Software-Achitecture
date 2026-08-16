package neobanca;

public class CreditoPanelesSolares extends PrestamoPersonal implements ProductoSostenible {
    public CreditoPanelesSolares(String numero, double monto, int cuotas, SeguroVida seguroVida) {
        super(numero, monto, cuotas, seguroVida);
    }

    @Override
    public String generarCertificadoEcologico() {
        return "CERTIFICADO ECOLOGICO - Crédito para paneles solares: " + getNumero();
    }
}
