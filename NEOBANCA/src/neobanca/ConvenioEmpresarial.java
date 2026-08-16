package neobanca;

public class ConvenioEmpresarial {
    private final String codigo;
    private final String nombre;
    private final Empresa empresa;
    private boolean vigente = true;

    public ConvenioEmpresarial(String codigo, String nombre, Empresa empresa) {
        if (empresa == null) throw new IllegalArgumentException("Empresa requerida.");
        this.codigo = codigo;
        this.nombre = nombre;
        this.empresa = empresa;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Empresa getEmpresa() { return empresa; }
    public boolean isVigente() { return vigente && empresa.isActiva(); }
    public void cancelar() { vigente = false; }
}
