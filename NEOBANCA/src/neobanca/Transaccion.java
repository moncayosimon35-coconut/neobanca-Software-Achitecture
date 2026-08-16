package neobanca;

import java.time.LocalDateTime;

public record Transaccion(LocalDateTime fecha, String tipo, double valor) {
    public Transaccion {
        if (fecha == null || tipo == null || tipo.isBlank() || valor <= 0) {
            throw new IllegalArgumentException("Transacción inválida.");
        }
    }
}
