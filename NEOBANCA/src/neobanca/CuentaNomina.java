package neobanca;

public class CuentaNomina extends Cuenta implements AcumuladorPuntos {
    private ConvenioEmpresarial convenio;
    private boolean reglasEspeciales = true;

    public CuentaNomina(String numero, double saldoInicial, ConvenioEmpresarial convenio) {
        super(numero, saldoInicial);
        if (convenio == null) throw new IllegalArgumentException("La cuenta de nómina requiere convenio.");
        this.convenio = convenio;
    }

    public ConvenioEmpresarial getConvenio() { return convenio; }
    public boolean tieneReglasEspeciales() { return reglasEspeciales; }

    public void actualizarReglasSiDesapareceConvenio() {
        if (convenio != null && !convenio.isVigente()) {
            convenio = null;
            reglasEspeciales = false;
        }
    }

    @Override
    public int acumularPuntos(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("El valor debe ser positivo.");
        return (int) Math.floor(valor / 5000.0);
    }
}
