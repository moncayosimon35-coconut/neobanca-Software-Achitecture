package neobanca;

public class ChipSeguridad {
    private final String identificador;
    private boolean destruido;

    public ChipSeguridad(String identificador) { this.identificador = identificador; }
    public String getIdentificador() { return identificador; }
    public boolean isDestruido() { return destruido; }
    void destruirLogicamente() { destruido = true; }
}
