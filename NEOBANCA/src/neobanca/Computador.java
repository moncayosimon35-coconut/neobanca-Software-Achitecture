package neobanca;

public class Computador {
    private final String serial;
    private Empleado asignadoA;

    public Computador(String serial) { this.serial = serial; }
    public String getSerial() { return serial; }
    public Empleado getAsignadoA() { return asignadoA; }
    void asignarA(Empleado empleado) { this.asignadoA = empleado; }
    void liberar() { this.asignadoA = null; }
}
