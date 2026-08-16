package neobanca;

public abstract class Empleado extends Persona {
    private final String idCorporativo;
    private Computador computador;
    private boolean activo = true;

    protected Empleado(String nombre, String id, String email, String idCorporativo) {
        super(nombre, id, email);
        this.idCorporativo = idCorporativo;
    }

    public String getIdCorporativo() { return idCorporativo; }
    public Computador getComputador() { return computador; }
    public boolean isActivo() { return activo; }

    void asignarComputador(Computador computador) {
        if (computador == null) throw new IllegalArgumentException("Computador inválido.");
        if (this.computador != null) this.computador.liberar();
        this.computador = computador;
        computador.asignarA(this);
    }

    public void retirarse(Banco banco) {
        if (!activo) return;
        activo = false;
        if (computador != null) {
            Computador equipo = computador;
            computador = null;
            equipo.liberar();
            if (banco != null) banco.recibirComputadorLiberado(equipo);
        }
    }
}
