package neobanca;

public class TalonarioRetiro {
    private final String numero;
    private boolean valido = true;

    public TalonarioRetiro(String numero) { this.numero = numero; }
    public String getNumero() { return numero; }
    public boolean isValido() { return valido; }
    void invalidar() { valido = false; }
}
