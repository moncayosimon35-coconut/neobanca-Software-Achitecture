package neobanca;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ProductoFinanciero {
    private final String numero;
    private double saldo;
    private boolean activo = true;
    private final List<Transaccion> transacciones = new ArrayList<>();

    protected ProductoFinanciero(String numero, double saldoInicial) {
        if (numero == null || numero.isBlank()) throw new IllegalArgumentException("Número inválido.");
        if (saldoInicial < 0) throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        this.numero = numero;
        this.saldo = saldoInicial;
        if (saldoInicial > 0) registrarMovimiento("APERTURA", saldoInicial);
    }

    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public boolean isActivo() { return activo; }
    public List<Transaccion> getTransacciones() { return Collections.unmodifiableList(transacciones); }

    public final void depositar(double valor) {
        validarOperacion(valor);
        saldo += valor;
        registrarMovimiento("DEPOSITO", valor);
    }

    public final void retirar(double valor) {
        validarOperacion(valor);
        if (saldo - valor < 0) throw new IllegalArgumentException("El saldo no puede quedar negativo.");
        saldo -= valor;
        registrarMovimiento("RETIRO", valor);
    }

    public void cerrar(Banco banco) {
        if (!activo) return;
        if (banco == null) throw new IllegalArgumentException("Banco requerido para cerrar el producto.");
        banco.getArchivoHistorico().archivar(numero, transacciones);
        activo = false;
    }

    protected final void validarActivo() {
        if (!activo) throw new IllegalStateException("El producto está cerrado.");
    }

    private void validarOperacion(double valor) {
        validarActivo();
        if (valor <= 0) throw new IllegalArgumentException("El valor debe ser positivo.");
    }

    private void registrarMovimiento(String tipo, double valor) {
        transacciones.add(new Transaccion(LocalDateTime.now(), tipo, valor));
    }
}
