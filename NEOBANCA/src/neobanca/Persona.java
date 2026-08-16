package neobanca;

public abstract class Persona {
    private final String nombre;
    private final String id;
    private final String email;

    protected Persona(String nombre, String id, String email) {
        this.nombre = nombre;
        this.id = id;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public String getId() { return id; }
    public String getEmail() { return email; }
}
