package neobanca;

public class ATM {
    private final String id;
    private Sucursal sucursal;

    public ATM(String id) { this.id = id; }
    public String getId() { return id; }
    public Sucursal getSucursal() { return sucursal; }
    void asignarSucursal(Sucursal sucursal) { this.sucursal = sucursal; }
}
