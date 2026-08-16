package neobanca;

import java.util.ArrayList;
import java.util.List;

public class Sucursal {
    private final String codigo;
    private final String direccion;
    private final List<Cajero> cajeros = new ArrayList<>();
    private final List<ATM> atms = new ArrayList<>();
    private boolean abierta = true;

    public Sucursal(String codigo, String direccion) {
        this.codigo = codigo;
        this.direccion = direccion;
    }

    public String getCodigo() { return codigo; }
    public String getDireccion() { return direccion; }
    public boolean isAbierta() { return abierta; }
    public List<Cajero> getCajeros() { return List.copyOf(cajeros); }
    public List<ATM> getAtms() { return List.copyOf(atms); }

    public void agregarCajero(Cajero cajero) {
        if (cajero == null || !cajero.isActivo()) throw new IllegalArgumentException("Cajero inválido.");
        if (!cajeros.contains(cajero)) cajeros.add(cajero);
        cajero.asignarSucursal(this);
    }

    public void agregarATM(ATM atm) {
        if (atm == null) throw new IllegalArgumentException("ATM inválido.");
        if (!atms.contains(atm)) atms.add(atm);
        atm.asignarSucursal(this);
    }

    public void cerrarYReasignar(Sucursal nuevaSucursal) {
        if (nuevaSucursal == null || nuevaSucursal == this || !nuevaSucursal.abierta) {
            throw new IllegalArgumentException("Debe existir una sucursal disponible.");
        }
        for (Cajero cajero : new ArrayList<>(cajeros)) nuevaSucursal.agregarCajero(cajero);
        for (ATM atm : new ArrayList<>(atms)) nuevaSucursal.agregarATM(atm);
        cajeros.clear();
        atms.clear();
        abierta = false;
    }
}
