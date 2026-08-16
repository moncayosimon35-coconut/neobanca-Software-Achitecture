package neobanca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Cuenta extends ProductoFinanciero {
    private final List<Beneficiario> beneficiarios = new ArrayList<>();

    protected Cuenta(String numero, double saldoInicial) {
        super(numero, saldoInicial);
    }

    public void registrarBeneficiario(Beneficiario beneficiario) {
        if (beneficiario == null) throw new IllegalArgumentException("Beneficiario inválido.");
        if (!beneficiarios.contains(beneficiario)) beneficiarios.add(beneficiario);
    }

    public List<Beneficiario> getBeneficiarios() {
        return Collections.unmodifiableList(beneficiarios);
    }
}
