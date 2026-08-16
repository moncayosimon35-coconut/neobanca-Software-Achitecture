package neobanca;

public class Cajero extends Empleado {
    private final int numeroCubiculo;
    private Sucursal sucursal;

    public Cajero(String nombre, String id, String email, String idCorporativo, int numeroCubiculo) {
        super(nombre, id, email, idCorporativo);
        if (numeroCubiculo <= 0) throw new IllegalArgumentException("Cubículo inválido.");
        this.numeroCubiculo = numeroCubiculo;
    }

    public int getNumeroCubiculo() { return numeroCubiculo; }
    public Sucursal getSucursal() { return sucursal; }
    void asignarSucursal(Sucursal sucursal) { this.sucursal = sucursal; }
}
