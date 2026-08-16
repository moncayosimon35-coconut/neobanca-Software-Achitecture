package neobanca;

import java.util.List;

public record RegistroHistorico(String numeroProducto, List<Transaccion> transacciones, int añosRetencion) {}
