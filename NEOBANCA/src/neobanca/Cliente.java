package neobanca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Cliente extends Persona {
    private double puntajeCrediticio;
    private final List<ProductoFinanciero> productos = new ArrayList<>();

    protected Cliente(String nombre, String id, String email, double puntajeCrediticio) {
        super(nombre, id, email);
        setPuntajeCrediticio(puntajeCrediticio);
    }

    public double getPuntajeCrediticio() { return puntajeCrediticio; }

    public final void setPuntajeCrediticio(double puntajeCrediticio) {
        if (puntajeCrediticio < 0) {
            throw new IllegalArgumentException("El puntaje crediticio no puede ser negativo.");
        }
        this.puntajeCrediticio = puntajeCrediticio;
    }

    public void agregarProducto(ProductoFinanciero producto) {
        if (producto == null) throw new IllegalArgumentException("Producto inválido.");
        if (!productos.contains(producto)) productos.add(producto);
    }

    public List<ProductoFinanciero> getProductos() {
        return Collections.unmodifiableList(productos);
    }
}
