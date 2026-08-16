package neobanca;

public class Empresa extends Cliente {
    private final String nit;
    private PersonaNatural representanteLegal;
    private boolean activa = true;

    public Empresa(String nombre, String id, String email, double puntajeCrediticio,
                   String nit, PersonaNatural representanteLegal) {
        super(nombre, id, email, puntajeCrediticio);
        if (nit == null || nit.isBlank()) throw new IllegalArgumentException("NIT inválido.");
        this.nit = nit;
        setRepresentanteLegal(representanteLegal);
    }

    public String getNit() { return nit; }
    public PersonaNatural getRepresentanteLegal() { return representanteLegal; }
    public boolean isActiva() { return activa; }

    public final void setRepresentanteLegal(PersonaNatural representanteLegal) {
        if (representanteLegal == null) throw new IllegalArgumentException("Representante legal requerido.");
        this.representanteLegal = representanteLegal;
    }

    public void desaparecer() { activa = false; }
}
