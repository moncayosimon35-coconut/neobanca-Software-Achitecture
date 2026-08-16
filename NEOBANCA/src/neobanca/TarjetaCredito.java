package neobanca;

public class TarjetaCredito extends ProductoFinanciero implements AcumuladorPuntos {
    private final double cupo;
    private final String fechaCorte;
    private final ChipSeguridad chip;
    private final BandaMagnetica banda;

    public TarjetaCredito(String numero, double cupo, String fechaCorte,
                          ChipSeguridad chip, BandaMagnetica banda) {
        super(numero, 0);
        if (cupo <= 0) throw new IllegalArgumentException("El cupo debe ser positivo.");
        if (chip == null || banda == null) throw new IllegalArgumentException("Chip y banda son obligatorios.");
        this.cupo = cupo;
        this.fechaCorte = fechaCorte;
        this.chip = chip;
        this.banda = banda;
    }

    public double getCupo() { return cupo; }
    public String getFechaCorte() { return fechaCorte; }
    public ChipSeguridad getChip() { return chip; }
    public BandaMagnetica getBanda() { return banda; }

    @Override
    public void cerrar(Banco banco) {
        if (!isActivo()) return;
        chip.destruirLogicamente();
        banda.destruirLogicamente();
        super.cerrar(banco);
    }

    @Override
    public int acumularPuntos(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("El valor debe ser positivo.");
        return (int) Math.floor(valor / 2000.0);
    }
}
