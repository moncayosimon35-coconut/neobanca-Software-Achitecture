package neobanca;

public class AsesorExterno extends Empleado {
    private String zonaGeografica;

    public AsesorExterno(String nombre, String id, String email,
                         String idCorporativo, String zonaGeografica) {
        super(nombre, id, email, idCorporativo);
        this.zonaGeografica = zonaGeografica;
    }

    public String getZonaGeografica() { return zonaGeografica; }
    public void setZonaGeografica(String zonaGeografica) { this.zonaGeografica = zonaGeografica; }
}
