package Dominio;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private static int contador = 0;
    private final int idReserva;
    private Socio socio;
    private Cancha cancha;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private double duracionHoras;
    private double montoExtras;
    private LocalDate fechaReserva;
    private boolean seAbonoCompletamente;
    private String observacion;

    public Reserva(Socio socio, Cancha cancha, LocalDate fecha, LocalTime horaInicio, double duracionHoras, LocalDate fechaReserva) {
        this.idReserva = ++contador;
        this.socio = socio;
        this.cancha = cancha;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracionHoras = duracionHoras;
        this.montoExtras = 0.0;
        this.fechaReserva = fechaReserva;
        this.seAbonoCompletamente = false;
        this.observacion = "";
    }

    public LocalTime getHoraFin() {
        long minutos = (long) (duracionHoras * 60);
        return horaInicio.plusMinutes(minutos);
    }

    public int getIdReserva() {
        return idReserva;
    }

    public Socio getSocio() {
        return socio;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getMontoExtras() {
        return montoExtras;
    }

    public void setMontoExtras(double montoExtras) {
        this.montoExtras = montoExtras;
    }

    public boolean isSeAbonoCompletamente() {
        return seAbonoCompletamente;
    }

    public void setSeAbonoCompletamente(boolean seAbonoCompletamente) {
        this.seAbonoCompletamente = seAbonoCompletamente;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", socio=" + socio +
                ", cancha=" + cancha +
                ", fecha=" + fecha +
                ", horaInicio=" + horaInicio +
                ", duracionHoras=" + duracionHoras +
                ", montoExtras=" + montoExtras +
                ", fechaReserva=" + fechaReserva +
                ", seAbonoCompletamente=" + seAbonoCompletamente +
                ", observacion='" + observacion + '\'' +
                '}';
    }
}
