package neobanca;

import java.util.List;

public class Main {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        pruebas++;
        if (!condicion) throw new AssertionError("FALLO: " + nombre);
        System.out.println("[OK] " + nombre);
    }

    private static void debeFallar(Runnable accion, String nombre) {
        pruebas++;
        try {
            accion.run();
            throw new AssertionError("FALLO: " + nombre + " (no lanzó excepción)");
        } catch (IllegalArgumentException | IllegalStateException esperado) {
            System.out.println("[OK] " + nombre);
        }
    }

    public static void main(String[] args) {
        Banco banco = new Banco();

        PersonaNatural ana = new PersonaNatural("Ana Torres", "PN001", "ana@correo.com", 780);
        Empresa empresa = new Empresa("EcoTech SAS", "PJ001", "contacto@ecotech.com", 820,
                "900123456-7", ana);
        Beneficiario beneficiario = new Beneficiario("Luis Pérez", "BEN001", "luis@correo.com");

        comprobar(empresa.getRepresentanteLegal() == ana, "Empresa tiene representante legal");
        comprobar(empresa.getNit().equals("900123456-7"), "Empresa tiene NIT");

        CuentaAhorros ahorros = new CuentaAhorros("CTA-001", 1_000_000, 0.01,
                new TalonarioRetiro("TAL-001"));
        ahorros.registrarBeneficiario(beneficiario);
        ana.agregarProducto(ahorros);
        comprobar(ahorros.getBeneficiarios().contains(beneficiario), "Cliente registra beneficiario en su cuenta");
        comprobar(ana.getProductos().contains(ahorros), "Cliente tiene la cuenta registrada como producto");

        double saldoInicial = ahorros.getSaldo();
        ahorros.depositar(200_000);
        ahorros.retirar(100_000);
        ahorros.aplicarInteresMensual();
        comprobar(ahorros.getSaldo() > saldoInicial, "Cuenta de ahorros aplica interés mensual");
        debeFallar(() -> ahorros.retirar(10_000_000), "Retiro no permite saldo negativo");

        ConvenioEmpresarial convenio = new ConvenioEmpresarial("CON-001", "EcoTech", empresa);
        CuentaNomina nomina = new CuentaNomina("NOM-001", 500_000, convenio);
        empresa.agregarProducto(nomina);
        empresa.desaparecer();
        nomina.actualizarReglasSiDesapareceConvenio();
        comprobar(nomina.getConvenio() == null && !nomina.tieneReglasEspeciales(),
                "Cuenta nómina continúa y cambia sus reglas al desaparecer el convenio");

        TarjetaCredito tarjeta = new TarjetaCredito("TC-001", 5_000_000, "25",
                new ChipSeguridad("CHIP-001"), new BandaMagnetica());
        ana.agregarProducto(tarjeta);
        comprobar(tarjeta.acumularPuntos(100_000) == 50, "Tarjeta acumula Puntos Colombia");

        SeguroVida seguro = new SeguroVida("POL-001", 20_000_000);
        PrestamoPersonal prestamo = new PrestamoPersonal("PRE-001", 8_000_000, 24, seguro);
        ana.agregarProducto(prestamo);
        debeFallar(() -> new PrestamoPersonal("PRE-X", 1000, 12, null),
                "Préstamo exige Seguro de Vida");
        debeFallar(() -> new PrestamoPersonal("PRE-Y", 2_000_000, 12,
                        new SeguroVida("POL-X", 1_000_000)),
                "Seguro de Vida debe cubrir la deuda");

        CreditoPanelesSolares verde = new CreditoPanelesSolares("VERDE-001", 12_000_000, 36,
                new SeguroVida("POL-002", 15_000_000));
        CuentaReforestacion reforestacion = new CuentaReforestacion("VERDE-002", 700_000);
        List<ProductoSostenible> productosVerdes = List.of(verde, reforestacion);
        comprobar(productosVerdes.get(0).generarCertificadoEcologico().contains("VERDE-001"),
                "Crédito verde genera certificado mediante la interfaz");
        comprobar(productosVerdes.get(1).generarCertificadoEcologico().contains("VERDE-002"),
                "Cuenta de reforestación genera certificado mediante la interfaz");

        tarjeta.cerrar(banco);
        comprobar(tarjeta.getChip().isDestruido(), "Al cerrar tarjeta se destruye el chip");
        comprobar(tarjeta.getBanda().isDestruida(), "Al cerrar tarjeta se destruye la banda");
        comprobar(!tarjeta.isActivo(), "Tarjeta queda cerrada");

        int movimientosAntesDeCerrar = ahorros.getTransacciones().size();
        ahorros.cerrar(banco);
        comprobar(!ahorros.getTalonario().isValido(), "Al cerrar cuenta se invalida el talonario");
        RegistroHistorico historico = banco.getArchivoHistorico().getRegistros().stream()
                .filter(r -> r.numeroProducto().equals("CTA-001"))
                .findFirst().orElseThrow();
        comprobar(historico.transacciones().size() == movimientosAntesDeCerrar,
                "Transacciones se conservan en archivo histórico");
        comprobar(historico.añosRetencion() == 10, "Archivo histórico conserva 10 años");
        comprobar(ahorros.getTransacciones().size() == movimientosAntesDeCerrar,
                "Historial original permanece accesible durante el ciclo del objeto");

        Sucursal centro = new Sucursal("S001", "Carrera 10 #20-30");
        Sucursal norte = new Sucursal("S002", "Carrera 30 #50-60");
        banco.agregarSucursal(centro);
        banco.agregarSucursal(norte);
        Cajero cajero = new Cajero("Carlos Ruiz", "E001", "carlos@banco.com", "EMP001", 12);
        AsesorExterno asesor = new AsesorExterno("Marta Gómez", "E002", "marta@banco.com", "EMP002", "Zona Norte");
        ATM atm = new ATM("ATM001");
        centro.agregarCajero(cajero);
        centro.agregarATM(atm);
        comprobar(cajero.getSucursal() == centro && atm.getSucursal() == centro,
                "Cajero y ATM pertenecen a la sucursal");

        Computador pcCajero = new Computador("PC-001");
        Computador pcAsesor = new Computador("PC-002");
        banco.registrarComputador(pcCajero);
        banco.registrarComputador(pcAsesor);
        banco.asignarComputador(cajero, pcCajero);
        banco.asignarComputador(asesor, pcAsesor);
        comprobar(banco.getInventarioComputadores().isEmpty(), "Computadores asignados salen del inventario");

        centro.cerrarYReasignar(norte);
        comprobar(cajero.getSucursal() == norte, "Cajero se reasigna al cerrar sucursal");
        comprobar(atm.getSucursal() == norte, "ATM se reasigna al cerrar sucursal");
        comprobar(!centro.isAbierta(), "Sucursal queda cerrada");

        asesor.retirarse(banco);
        comprobar(asesor.getComputador() == null && pcAsesor.getAsignadoA() == null,
                "Al retirarse el empleado se libera su computador");
        comprobar(banco.getInventarioComputadores().contains(pcAsesor),
                "Computador liberado vuelve al inventario");

        List<AcumuladorPuntos> productos = List.of(tarjeta, nomina);
        comprobar(productos.stream().mapToInt(p -> p.acumularPuntos(100_000)).sum() == 70,
                "Polimorfismo de la interfaz AcumuladorPuntos");

        comprobar(banco.getArchivoHistorico().getRegistros().size() >= 2,
                "El banco conserva registros históricos de productos cerrados");

        System.out.println("\nPRUEBAS COMPLETADAS: " + pruebas + " OK");
    }
}
