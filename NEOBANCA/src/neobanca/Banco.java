package neobanca;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private final List<Sucursal> sucursales = new ArrayList<>();
    private final List<Computador> inventarioComputadores = new ArrayList<>();
    private final ArchivoHistorico archivoHistorico = new ArchivoHistorico();

    public void agregarSucursal(Sucursal sucursal) {
        if (sucursal == null) throw new IllegalArgumentException("Sucursal inválida.");
        if (!sucursales.contains(sucursal)) sucursales.add(sucursal);
    }

    public void registrarComputador(Computador computador) {
        if (computador == null) throw new IllegalArgumentException("Computador inválido.");
        if (!inventarioComputadores.contains(computador) && computador.getAsignadoA() == null) {
            inventarioComputadores.add(computador);
        }
    }

    public void asignarComputador(Empleado empleado, Computador computador) {
        if (empleado == null || computador == null) throw new IllegalArgumentException("Asignación inválida.");
        if (!inventarioComputadores.remove(computador)) {
            throw new IllegalStateException("El computador no está disponible en inventario.");
        }
        empleado.asignarComputador(computador);
    }

    public void recibirComputadorLiberado(Computador computador) { registrarComputador(computador); }
    public ArchivoHistorico getArchivoHistorico() { return archivoHistorico; }
    public List<Computador> getInventarioComputadores() { return List.copyOf(inventarioComputadores); }
}
