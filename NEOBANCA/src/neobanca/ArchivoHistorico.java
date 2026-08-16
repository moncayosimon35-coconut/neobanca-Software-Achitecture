package neobanca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArchivoHistorico {
    public static final int AÑOS_RETENCION = 10;
    private final List<RegistroHistorico> registros = new ArrayList<>();

    public void archivar(String numeroProducto, List<Transaccion> transacciones) {
        if (numeroProducto == null || transacciones == null) throw new IllegalArgumentException("Datos inválidos.");
        registros.add(new RegistroHistorico(numeroProducto, List.copyOf(transacciones), AÑOS_RETENCION));
    }

    public List<RegistroHistorico> getRegistros() { return Collections.unmodifiableList(registros); }
}
