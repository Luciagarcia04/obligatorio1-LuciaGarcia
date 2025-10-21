package Control;

import Dominio.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Collectors;

public class GestorClub {

    // Colecciones de Datos
    private ArrayList<Socio> socios;
    private ArrayList<Cancha> canchas;
    private ArrayList<Tarifa> tarifas;
    private ArrayList<Reserva> reservas;

    public GestorClub() {
        this.socios = new ArrayList<>();
        this.canchas = new ArrayList<>();
        this.tarifas = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    // SOCIO
    public void agregarSocio(Socio s) {
        this.socios.add(s);
    }

    public Socio buscarSocioPorId(int id) {
        for (Socio s : socios) {
            if (s.getIdSocio() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean modificarSocio(int id, String nuevoNombre, String nuevoApePaterno, String nuevoApeMaterno, String nuevoCi, LocalDate nuevoFchNacimiento, String nuevoTelefono, String nuevoPais) {
        Socio s = buscarSocioPorId(id);
        if (s != null) {
            s.setNombre(nuevoNombre);
            s.setApePaterno(nuevoApePaterno);
            s.setApeMaterno(nuevoApeMaterno);
            s.setCi(nuevoCi);
            s.setFchNacimiento(nuevoFchNacimiento);
            s.setTelefono(nuevoTelefono);
            s.setPais(nuevoPais);
            return true;
        }
        return false;
    }

    public boolean eliminarSocio(int id) {
        Socio s = buscarSocioPorId(id);
        return s != null && socios.remove(s);
    }

    public ArrayList<Socio> listarSocios() {
        return socios;
    }

    // CANCHA
    public void agregarCancha(Cancha c) {
        this.canchas.add(c);
    }

    public Cancha buscarCanchaPorId(int id) {
        for (Cancha c : canchas) {
            if (c.getIdCancha() == id) {
                return c;
            }
        }
        return null;
    }

    public boolean modificarCancha(int id, String nuevoNombre, String nuevoDeporte, boolean esCubierta, int capacidad, String caracteristicas, String nuevoEstado) {
        Cancha c = buscarCanchaPorId(id);
        if (c != null) {
            c.setNombre(nuevoNombre);
            c.setDeporte(nuevoDeporte);
            c.setEsCubierta(esCubierta);
            c.setCapacidad(capacidad);
            c.setCaracteristicas(caracteristicas);
            c.setEstado(nuevoEstado);
            return true;
        }
        return false;
    }

    public ArrayList<Cancha> listarCanchas() {
        return canchas;
    }

    public ArrayList<Cancha> consultarPorNombre(String nombre) {
        // Convierte a minúsculas para hacer una búsqueda que no distinga mayúsculas/minúsculas
        return canchas.stream()
                .filter(c -> c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Cancha> consultarPorDeporte(String deporte) {
        // Devuelve una lista de canchas que tienen ese deporte
        return canchas.stream()
                .filter(c -> c.getDeporte().equalsIgnoreCase(deporte))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Cancha> consultarPorCondicion(boolean esCubierta) {
        return canchas.stream()
                .filter(c -> c.isEsCubierta() == esCubierta)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Cancha> consultarCanchasConOsinReserva(LocalDate fecha, boolean conReserva) {
        // Obtener los IDs de las canchas que SÍ tienen reservas en esa fecha
        ArrayList<Integer> canchasReservadasIds = reservas.stream()
                .filter(r -> r.getFecha().isEqual(fecha))
                .map(r -> r.getCancha().getIdCancha())
                .distinct() // Garantiza que cada cancha aparezca solo una vez
                .collect(Collectors.toCollection(ArrayList::new));

        return canchas.stream()
                .filter(c -> {
                    boolean estaReservada = canchasReservadasIds.contains(c.getIdCancha());

                    return conReserva ? estaReservada : !estaReservada;
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // RESERVA
    public Reserva buscarReservaPorId(int id) {
        for (Reserva r : reservas) {
            if (r.getIdReserva() == id) {
                return r;
            }
        }
        return null;
    }

    public int agregarReserva(int idSocio, int idCancha, LocalDate fecha, LocalTime horaInicio, double duracionHoras, LocalDate fechaReserva) {

        Socio socio = buscarSocioPorId(idSocio);
        if (socio == null) {
            return -1; // Socio no existe
        }

        Cancha cancha = buscarCanchaPorId(idCancha);
        if (cancha == null) {
            return -2;
        }

        if (validarSuperposicion(cancha, fecha, horaInicio, duracionHoras)) {
            return -3; // Turno ocupado
        }

        Reserva nuevaReserva = new Reserva(socio, cancha, fecha, horaInicio, duracionHoras, fechaReserva);
        this.reservas.add(nuevaReserva);

        return 1;
    }

    public boolean eliminarReserva(int id) {
        Reserva r = buscarReservaPorId(id);
        return r != null && reservas.remove(r);
    }

    public ArrayList<Reserva> listarReservas() {
        return reservas;
    }

    // Guarda el valor de costoextra
    public boolean modificarReservaExtras(int id, double nuevoMontoExtras, boolean seAbonoCompletamente) {
        Reserva r = buscarReservaPorId(id);

        if (r != null) {
            // Actualiza el monto de extras (servicios adicionales)
            r.setMontoExtras(nuevoMontoExtras);

            r.setSeAbonoCompletamente(seAbonoCompletamente);

            return true;
        }
        return false;
    }

    // TARIFA
    public void agregarTarifa(Tarifa t) {
        this.tarifas.add(t);
    }

    public ArrayList<Tarifa> listarTarifas() {
        return tarifas;
    }

    public boolean validarSuperposicion(Cancha cancha, LocalDate fecha, LocalTime horaInicio, double duracionHoras) {
        long minutos = (long) (duracionHoras * 60);
        LocalTime horaFinNueva = horaInicio.plusMinutes(minutos);

        for (Reserva r : reservas) {
            if (r.getCancha().equals(cancha) && r.getFecha().isEqual(fecha)) {

                LocalTime hI_existente = r.getHoraInicio();
                LocalTime hF_existente = r.getHoraFin();

                boolean superposicion =
                        (horaInicio.isBefore(hF_existente) && horaFinNueva.isAfter(hI_existente));

                if (superposicion) {
                    return true;
                }
            }
        }
        return false;
    }

    public Tarifa obtenerTarifaVigente(String deporte, LocalDate fecha, boolean esCubierta) {
        Tarifa tarifaEncontrada = null;

        for (Tarifa t : tarifas) {
            if (t.getDeporte().equalsIgnoreCase(deporte) && t.isEsCubierta() == esCubierta) {

                if (!t.getFechaVigencia().isAfter(fecha)) {

                    if (tarifaEncontrada == null || t.getFechaVigencia().isAfter(tarifaEncontrada.getFechaVigencia())) {
                        tarifaEncontrada = t;
                    }
                }
            }
        }
        return tarifaEncontrada;
    }

    public double calcularSaldoFinal(int idReserva) {
        Reserva r = buscarReservaPorId(idReserva);
        if (r == null) return -1.0;

        Tarifa tarifa = obtenerTarifaVigente(
                r.getCancha().getDeporte(),
                r.getFecha(),
                r.getCancha().isEsCubierta()
        );

        if (tarifa == null) return -2.0; // Tarifa no encontrada

        double costoTurnoBase = tarifa.getCostoHora() * r.getDuracionHoras();

        if (r.isSeAbonoCompletamente()) {
            return r.getMontoExtras();
        } else {
            return costoTurnoBase + r.getMontoExtras();
        }

    }
}