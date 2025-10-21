package Menu;

import Control.GestorClub;
import Dominio.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static GestorClub gestor = new GestorClub();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // =================================================================
        // BLOQUE DE INICIALIZACIÓN DE DATOS (Solo para pruebas)
        // =================================================================
        LocalDate HOY = LocalDate.now();
        LocalDate HACE_UN_MES = HOY.minusMonths(1);

        System.out.println("--- CARGANDO DATOS INICIALES ---");

        // CARGA DE SOCIOS
        Socio s1 = new Socio("Juan", "Perez", "1234567-8", HOY.minusYears(30), "099111222", "Uruguay");
        Socio s2 = new Socio("Ana", "Gómez", "8765432-1", HOY.minusYears(25), "098333444", "Argentina");
        s2.setApeMaterno("Rodríguez");
        gestor.agregarSocio(s1);
        gestor.agregarSocio(s2);

        // CARGA DE CANCHAS
        Cancha c1 = new Cancha("Cancha Central", "Fútbol", false, 10, "Pasto sintético");
        Cancha c2 = new Cancha("Court 1", "Tenis", true, 2, "Piso rápido");
        Cancha c3 = new Cancha("Media Luna", "Básquet", false, 15, "Asfalto");
        gestor.agregarCancha(c1);
        gestor.agregarCancha(c2);
        gestor.agregarCancha(c3);

        // CARGA DE TARIFAS
        Tarifa t1 = new Tarifa(500.0, "Fútbol", HACE_UN_MES, false);
        Tarifa t2 = new Tarifa(750.0, "Fútbol", HOY.minusDays(5), false);
        Tarifa t3 = new Tarifa(1000.0, "Tenis", HOY, true);
        Tarifa t4 = new Tarifa(600.0, "Básquet", HOY, false);
        gestor.agregarTarifa(t1);
        gestor.agregarTarifa(t2);
        gestor.agregarTarifa(t3);
        gestor.agregarTarifa(t4);

        // CARGA DE RESERVAS
        gestor.agregarReserva(s1.getIdSocio(), c1.getIdCancha(), HOY, LocalTime.of(18, 0), 1.0, HOY);
        // R2: Costo base 600 (Básquet) * 2.0 = 1200.0
        gestor.agregarReserva(s2.getIdSocio(), c3.getIdCancha(), HOY, LocalTime.of(20, 0), 2.0, HOY);
        // R3: Mañana (para prueba de disponibilidad)
        gestor.agregarReserva(s1.getIdSocio(), c2.getIdCancha(), HOY.plusDays(1), LocalTime.of(10, 0), 1.5, HOY);

        System.out.println("--- DATOS CARGADOS. INICIANDO SISTEMA ---\n");
        // =================================================================


        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    menuSocios();
                    break;
                case 2:
                    menuCanchas();
                    break;
                case 3:
                    menuReservas();
                    break;
                case 4:
                    menuTarifas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // =================================================================
    // MÉTODOS DE UTILIDAD (Entrada de Consola Segura)
    // =================================================================

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada no válida. Por favor, ingrese un número entero.");
            scanner.next();
            System.out.print(mensaje);
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada no válida. Por favor, ingrese un número decimal.");
            scanner.next();
            System.out.print(mensaje);
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    private static LocalTime leerHora(String mensaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime hora = null;
        while (hora == null) {
            System.out.print(mensaje + " (HH:MM): ");
            String input = scanner.nextLine().trim();
            try {
                hora = LocalTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de hora incorrecto. Use HH:MM (ej. 15:30).");
            }
        }
        return hora;
    }

    private static LocalDate leerFecha(String mensaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha = null;

        while (fecha == null) {
            System.out.print(mensaje + " (DD/MM/AAAA): ");
            String input = scanner.nextLine().trim();
            try {
                fecha = LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha incorrecto. Use DD/MM/AAAA.");
            }
        }
        return fecha;
    }

    // =================================================================
    // MENÚ PRINCIPAL
    // =================================================================

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- GESTIÓN DEL CLUB DEPORTIVO ---");
        System.out.println("1. Gestión de Socios");
        System.out.println("2. Gestión de Canchas");
        System.out.println("3. Gestión de Reservas y Pagos");
        System.out.println("4. Gestión de Tarifas");
        System.out.println("0. Salir");
        System.out.println("----------------------------------");
    }

    // =================================================================
    // MENÚ 1: SOCIOS
    // =================================================================

    private static void menuSocios() {
        System.out.println("\n--- MENÚ SOCIOS ---");
        System.out.println("1. Registrar Socio");
        System.out.println("2. Listar Todos");
        System.out.println("0. Volver al Menú Principal");

        int opcion = leerEntero("Seleccione una opción: ");

        switch (opcion) {
            case 1:
                registrarSocio();
                break;
            case 2:
                modificarSocio();
                break;
            case 3:
                eliminarSocio();
                break;
            case 4:
                listarSocios();
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no implementada o no válida.");
        }
    }

    private static void registrarSocio() {
        System.out.println("\n--- REGISTRAR NUEVO SOCIO ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido Paterno: ");
        String apaterno = scanner.nextLine();

        System.out.print("Apellido Materno (Opcional, presione Enter para omitir): ");
        String amaterno = scanner.nextLine();

        System.out.print("CI: ");
        String ci = scanner.nextLine();
        LocalDate fchNacimiento = leerFecha("Fecha de Nacimiento");
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("País: ");
        String pais = scanner.nextLine();

        Socio nuevoSocio = new Socio(nombre, apaterno, ci, fchNacimiento, telefono, pais);

        if (!amaterno.trim().isEmpty()) {
            nuevoSocio.setApeMaterno(amaterno);
        }

        gestor.agregarSocio(nuevoSocio);
        System.out.println("\n Socio registrado con ID: " + nuevoSocio.getIdSocio());
    }

    private static void modificarSocio() {
        System.out.println("\n--- MODIFICAR SOCIO ---");
        int idSocio = leerEntero("Ingrese el ID del Socio a modificar: ");

        Socio socioExistente = gestor.buscarSocioPorId(idSocio);

        if (socioExistente == null) {
            System.err.println("ERROR: No se encontró ningún socio con el ID " + idSocio);
            return;
        }

        System.out.println("\nSocio actual: " + socioExistente.getNombreCompleto() + " | Teléfono: " + socioExistente.getTelefono());
        System.out.println("Ingrese los nuevos datos (deje vacío y presione Enter para mantener el valor actual):");

        // 1. Nombre
        System.out.print("Nuevo Nombre [" + socioExistente.getNombre() + "]: ");
        String nuevoNombre = scanner.nextLine().trim();
        if (nuevoNombre.isEmpty()) {
            nuevoNombre = socioExistente.getNombre();
        }

        // 2. Apellido Paterno
        System.out.print("Nuevo Apellido Paterno [" + socioExistente.getApePaterno() + "]: ");
        String nuevoApaterno = scanner.nextLine().trim();
        if (nuevoApaterno.isEmpty()) {
            nuevoApaterno = socioExistente.getApePaterno();
        }

        // 3. Apellido Materno (maneja el caso opcional)
        String apeMaternoActual = socioExistente.getApeMaterno() != null ? socioExistente.getApeMaterno() : "";
        System.out.print("Nuevo Apellido Materno [" + apeMaternoActual + "]: ");
        String nuevoAmaterno = scanner.nextLine().trim();
        if (nuevoAmaterno.isEmpty()) {
            nuevoAmaterno = socioExistente.getApeMaterno();
        }

        // 4. Teléfono
        System.out.print("Nuevo Teléfono [" + socioExistente.getTelefono() + "]: ");
        String nuevoTelefono = scanner.nextLine().trim();
        if (nuevoTelefono.isEmpty()) {
            nuevoTelefono = socioExistente.getTelefono();
        }

        // 5. País
        System.out.print("Nuevo País [" + socioExistente.getPais() + "]: ");
        String nuevoPais = scanner.nextLine().trim();
        if (nuevoPais.isEmpty()) {
            nuevoPais = socioExistente.getPais();
        }

        // Llama al Gestor
        if (gestor.modificarSocio(
                idSocio,
                nuevoNombre,
                nuevoApaterno,
                nuevoAmaterno,
                socioExistente.getCi(),
                socioExistente.getFchNacimiento(),
                nuevoTelefono,
                nuevoPais
        )) {
            System.out.println(" Socio con ID " + idSocio + " modificado exitosamente.");
        } else {
            System.err.println(" ERROR: No se pudo modificar el socio.");
        }
    }

    private static void eliminarSocio() {
        System.out.println("\n--- ELIMINAR SOCIO ---");
        int idSocio = leerEntero("Ingrese el ID del Socio a eliminar: ");

        System.out.print("ATENCIÓN: Se eliminarán todos los datos del socio. ¿Confirmar (S/N)? ");
        String confirmacion = scanner.nextLine().trim();

        if (!confirmacion.equalsIgnoreCase("S")) {
            System.out.println("Operación cancelada.");
            return;
        }

        // Llama al Gestor
        if (gestor.eliminarSocio(idSocio)) {
            System.out.println("Socio con ID " + idSocio + " eliminado correctamente.");
            // NOTA: La lógica en el GestorClub debe manejar la eliminación de las reservas asociadas.
        } else {
            System.err.println("ERROR: No se encontró el socio o no se pudo eliminar.");
        }
    }

    private static void listarSocios() {
        if (gestor.listarSocios().isEmpty()) {
            System.out.println("No hay socios registrados.");
            return;
        }
        System.out.println("\n--- LISTADO DE SOCIOS ---");
        for (Socio s : gestor.listarSocios()) {
            System.out.println("ID: " + s.getIdSocio() + " | Nombre: " + s.getNombreCompleto() + " | CI: " + s.getCi());
        }
    }

    // =================================================================
    // MENÚ 2: CANCHAS (CRUD y Consultas)
    // =================================================================

    private static void menuCanchas() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ CANCHAS ---");
            System.out.println("1. Registrar Cancha");
            System.out.println("2. Modificar Cancha");
            System.out.println("3. Listar Todas las Canchas");
            System.out.println("4. Consultas y Reportes de Canchas");
            System.out.println("0. Volver al Menú Principal");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarCancha();
                    break;
                case 2:
                    modificarCancha();
                    break;
                case 3:
                    listarCanchas();
                    break;
                case 4:
                    menuConsultasCanchas();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void registrarCancha() {
        System.out.println("\n--- REGISTRAR CANCHA ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Deporte: ");
        String deporte = scanner.nextLine();
        System.out.print("¿Es Cubierta? (S/N): ");
        boolean esCubierta = scanner.nextLine().trim().equalsIgnoreCase("S");
        int capacidad = leerEntero("Capacidad Máxima: ");
        System.out.print("Características adicionales: ");
        String caracteristicas = scanner.nextLine();

        Cancha nuevaCancha = new Cancha(nombre, deporte, esCubierta, capacidad, caracteristicas);
        gestor.agregarCancha(nuevaCancha);
        System.out.println("Cancha registrada con ID: " + nuevaCancha.getIdCancha());
    }

    private static void modificarCancha() {
        System.out.println("\n--- MODIFICAR CANCHA ---");
        int idCancha = leerEntero("Ingrese el ID de la Cancha a modificar: ");

        Cancha canchaExistente = null;
        for (Cancha c : gestor.listarCanchas()) {
            if (c.getIdCancha() == idCancha) {
                canchaExistente = c;
                break;
            }
        }

        if (canchaExistente == null) {
            System.err.println(" ERROR: No se encontró ninguna cancha con el ID " + idCancha);
            return;
        }

        System.out.println("\nCancha a modificar: " + canchaExistente.getNombre() + " | Deporte: " + canchaExistente.getDeporte());
        System.out.println("Ingrese los nuevos datos (deje vacío y presione Enter para mantener el valor actual):");

        System.out.print("Nuevo Nombre [" + canchaExistente.getNombre() + "]: ");
        String nuevoNombre = scanner.nextLine().trim();
        if (nuevoNombre.isEmpty()) {
            nuevoNombre = canchaExistente.getNombre();
        }

        System.out.print("Nuevo Deporte [" + canchaExistente.getDeporte() + "]: ");
        String nuevoDeporte = scanner.nextLine().trim();
        if (nuevoDeporte.isEmpty()) {
            nuevoDeporte = canchaExistente.getDeporte();
        }

        System.out.print("¿Es Cubierta? (S/N) [" + (canchaExistente.isEsCubierta() ? "S" : "N") + "]: ");
        String respCubierta = scanner.nextLine().trim();
        boolean esCubierta = canchaExistente.isEsCubierta();
        if (respCubierta.equalsIgnoreCase("S")) {
            esCubierta = true;
        } else if (respCubierta.equalsIgnoreCase("N")) {
            esCubierta = false;
        }

        int nuevaCapacidad = leerEntero("Nueva Capacidad [" + canchaExistente.getCapacidad() + "]: ");

        System.out.print("Nuevas Características [" + canchaExistente.getCaracteristicas() + "]: ");
        String nuevasCaracteristicas = scanner.nextLine().trim();
        if (nuevasCaracteristicas.isEmpty()) {
            nuevasCaracteristicas = canchaExistente.getCaracteristicas();
        }

        System.out.print("Nuevo Estado (disponible/reservada/ocupada) [" + canchaExistente.getEstado() + "]: ");
        String nuevoEstado = scanner.nextLine().trim();
        if (nuevoEstado.isEmpty()) {
            nuevoEstado = canchaExistente.getEstado();
        }

        if (gestor.modificarCancha(
                idCancha,
                nuevoNombre,
                nuevoDeporte,
                esCubierta,
                nuevaCapacidad,
                nuevasCaracteristicas,
                nuevoEstado
        )) {
            System.out.println(" Cancha con ID " + idCancha + " modificada exitosamente.");
        } else {
            System.err.println(" ERROR: No se pudo modificar la cancha. Verifique el Gestor.");
        }
    }

    private static void listarCanchas() {
        if (gestor.listarCanchas().isEmpty()) {
            System.out.println("No hay canchas registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE CANCHAS ---");
        for (Cancha c : gestor.listarCanchas()) {
            System.out.println(c.toString());
        }
    }

    private static void menuConsultasCanchas() {
        System.out.println("\n--- CONSULTAS DE CANCHAS ---");
        System.out.println("1. Consultar por Deporte");
        System.out.println("2. Consultar por Nombre");
        System.out.println("3. Consultar por Condición (Cubierta/Descubierta)");
        System.out.println("4. Consultar por Disponibilidad en Fecha (Con/Sin Reserva)");
        System.out.println("0. Volver");

        int opcion = leerEntero("Seleccione una opción: ");
        ArrayList<Cancha> resultados = new ArrayList<>();

        switch (opcion) {
            case 1:
                System.out.print("Deporte a buscar: ");
                String deporte = scanner.nextLine();
                resultados = gestor.consultarPorDeporte(deporte);
                break;
            case 2:
                System.out.print("Nombre parcial o completo: ");
                String nombre = scanner.nextLine();
                resultados = gestor.consultarPorNombre(nombre);
                break;
            case 3:
                System.out.print("¿Desea ver Canchas Cubiertas (S) o Descubiertas (N)?: ");
                boolean esCubierta = scanner.nextLine().trim().equalsIgnoreCase("S");
                resultados = gestor.consultarPorCondicion(esCubierta);
                break;
            case 4:
                // Se ejecuta dos veces el método para mostrar ambos resultados
                LocalDate fecha = leerFecha("Ingrese la fecha de consulta");

                System.out.println("\n--- CANCHAS DISPONIBLES (SIN RESERVA) PARA LA FECHA INGRESADA ---");
                gestor.consultarCanchasConOsinReserva(fecha, false).forEach(c -> System.out.println("ID: " + c.getIdCancha() + " | " + c.getNombre() + " | Deporte: " + c.getDeporte()));

                System.out.println("\n--- CANCHAS NO DISPONIBLES (CON RESERVA) PARA LA FECHA INGRESADA ---");
                gestor.consultarCanchasConOsinReserva(fecha, true).forEach(c -> System.out.println("ID: " + c.getIdCancha() + " | " + c.getNombre() + " | Deporte: " + c.getDeporte()));
                return; // Salir después de mostrar los dos listados
            case 0:
                return;
            default:
                System.out.println("Opción no válida.");
                return;
        }

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron canchas con ese criterio.");
        } else {
            System.out.println("\n--- RESULTADOS DE LA CONSULTA (" + resultados.size() + ") ---");
            resultados.forEach(System.out::println);
        }
    }

    // =================================================================
    // MENÚ 3: RESERVAS Y PAGOS
    // =================================================================

    private static void menuReservas() {
        System.out.println("\n--- MENÚ RESERVAS ---");
        System.out.println("1. Registrar Reserva");
        System.out.println("2. Eliminar Reserva");
        System.out.println("3. Listar Todas las Reservas");
        System.out.println("4. Actualizar Pagos/Extras de Reserva");
        System.out.println("5. Calcular Saldo Final (Costo + Extras)");
        System.out.println("0. Volver");

        int opcion = leerEntero("Seleccione una opción: ");

        switch (opcion) {
            case 1:
                registrarReserva();
                break;
            case 2:
                eliminarReserva();
                break;
            case 3:
                listarReservas();
                break;
            case 4:
                modificarReservaExtras();
                break;
            case 5:
                calcularSaldoFinal();
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void registrarReserva() {
        System.out.println("\n--- REGISTRAR RESERVA ---");
        int idSocio = leerEntero("ID del Socio: ");
        int idCancha = leerEntero("ID de la Cancha: ");
        LocalDate fecha = leerFecha("Fecha de la Reserva");
        LocalTime horaInicio = leerHora("Hora de Inicio");
        double duracionHoras = leerDouble("Duración (en horas, ej. 1.5): ");
        LocalDate fechaReserva = LocalDate.now();

        int resultado = gestor.agregarReserva(idSocio, idCancha, fecha, horaInicio, duracionHoras, fechaReserva);

        if (resultado == 1) {
            System.out.println("\n Reserva registrada con éxito.");
        } else if (resultado == -1) {
            System.err.println("\n ERROR: Socio no encontrado.");
        } else if (resultado == -2) {
            System.err.println("\n ERROR: Cancha no encontrada.");
        } else if (resultado == -3) {
            System.err.println("\n ERROR: El turno está ocupado. Hay una superposición de horarios.");
        } else {
            System.err.println("\n ERROR Desconocido al registrar la reserva.");
        }
    }

    private static void eliminarReserva() {
        System.out.println("\n--- ELIMINAR RESERVA ---");

        int idReserva = leerEntero("Ingrese el ID de la Reserva a eliminar: ");

        System.out.print("ATENCIÓN: Está a punto de eliminar la reserva " + idReserva + ". ¿Confirmar (S/N)? ");
        String confirmacion = scanner.nextLine().trim();

        if (!confirmacion.equalsIgnoreCase("S")) {
            System.out.println("Operación de eliminación cancelada.");
            return;
        }

        if (gestor.eliminarReserva(idReserva)) {
            System.out.println("Reserva con ID " + idReserva + " eliminada exitosamente.");
        } else {
            System.err.println("ERROR: No se encontró la reserva con ID " + idReserva + " o no se pudo eliminar.");
        }
    }

    private static void listarReservas() {
        if (gestor.listarReservas().isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE RESERVAS ---");
        for (Reserva r : gestor.listarReservas()) {
            System.out.println("ID R: " + r.getIdReserva() +
                    " | Socio: " + r.getSocio().getNombre() +
                    " | Cancha: " + r.getCancha().getNombre() +
                    " | Fecha: " + r.getFecha() +
                    " | Hora: " + r.getHoraInicio() +
                    " | Pago Completo: " + (r.isSeAbonoCompletamente() ? "SÍ" : "NO"));
        }
    }

    private static void modificarReservaExtras() {
        System.out.println("\n--- MODIFICAR EXTRAS/ESTADO DE PAGO ---");
        int idReserva = leerEntero("ID de la Reserva a modificar: ");

        double montoExtras = leerDouble("Nuevo monto de Extras/Servicios Adicionales: ");

        System.out.print("¿La reserva fue abonada completamente? (S/N): ");
        boolean seAbonoCompletamente = scanner.nextLine().trim().equalsIgnoreCase("S");

        if (gestor.modificarReservaExtras(idReserva, montoExtras, seAbonoCompletamente)) {
            System.out.println("\n Reserva actualizada correctamente.");
        } else {
            System.err.println("\n ERROR: Reserva no encontrada.");
        }
    }

    private static void calcularSaldoFinal() {
        System.out.println("\n--- CALCULAR SALDO FINAL ---");
        int idReserva = leerEntero("ID de la Reserva: ");

        double saldo = gestor.calcularSaldoFinal(idReserva);

        if (saldo == -1.0) {
            System.err.println("\n ERROR: Reserva no encontrada.");
        } else if (saldo == -2.0) {
            System.err.println("\n ERROR: No se encontró una tarifa vigente para esta reserva.");
        } else {
            Reserva r = gestor.buscarReservaPorId(idReserva);
            System.out.println("\n--- DETALLE DE SALDO ---");
            if (r.isSeAbonoCompletamente()) {
                System.out.printf("Costo de Extras (Prepago): $%.2f%n", saldo);
                System.out.println("El pago total de la reserva ya fue realizado (Tarifa Congelada).");
            } else {
                System.out.printf("Costo de Turno (Tarifa Vigente * Duración): $%.2f%n", saldo - r.getMontoExtras());
                System.out.printf("Costo de Extras: $%.2f%n", r.getMontoExtras());
                System.out.printf("SALDO FINAL A PAGAR: $%.2f%n", saldo);
            }
        }
    }

    // =================================================================
    // MENÚ 4: TARIFAS
    // =================================================================

    private static void menuTarifas() {
        System.out.println("\n--- MENÚ TARIFAS ---");
        System.out.println("1. Registrar Nueva Tarifa");
        System.out.println("2. Listar Todas las Tarifas");
        System.out.println("0. Volver");

        int opcion = leerEntero("Seleccione una opción: ");

        switch (opcion) {
            case 1:
                registrarTarifa();
                break;
            case 2:
                listarTarifas();
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void registrarTarifa() {
        System.out.println("\n--- REGISTRAR NUEVA TARIFA ---");
        double costo = leerDouble("Costo por hora: ");
        System.out.print("Deporte asociado: ");
        String deporte = scanner.nextLine();
        LocalDate fechaVigencia = leerFecha("Fecha de entrada en vigencia");

        System.out.print("¿La tarifa es para canchas cubiertas? (S/N): ");
        String respuesta = scanner.nextLine().trim().toUpperCase();
        boolean esCubierta = respuesta.equals("S");

        Tarifa nuevaTarifa = new Tarifa(costo, deporte, fechaVigencia, esCubierta);

        gestor.agregarTarifa(nuevaTarifa);
        System.out.println("\n Tarifa registrada con ID: " + nuevaTarifa.getIdTarifa());
    }

    private static void listarTarifas() {
        if (gestor.listarTarifas().isEmpty()) {
            System.out.println("No hay tarifas registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE TARIFAS ---");
        for (Tarifa t : gestor.listarTarifas()) {
            System.out.println(t.toString());
        }
    }
}