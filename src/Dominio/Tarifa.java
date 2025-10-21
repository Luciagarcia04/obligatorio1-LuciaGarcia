package Dominio;

import java.time.LocalDate;

public class Tarifa {
    private static int contador = 0;
    private final int idTarifa;
    private double costoHora;
    private String deporte;
    private LocalDate fechaVigencia;
    private boolean esCubierta;

    public Tarifa(double costoHora, String deporte, LocalDate fechaVigencia, boolean esCubierta) {
        this.idTarifa = ++contador;
        this.costoHora = costoHora;
        this.deporte = deporte;
        this.fechaVigencia = fechaVigencia;
        this.esCubierta = esCubierta;
    }

    public int getIdTarifa() {
        return idTarifa;
    }

    public double getCostoHora() {
        return costoHora;
    }

    public String getDeporte() {
        return deporte;
    }

    public LocalDate getFechaVigencia() {
        return fechaVigencia;
    }

    public boolean isEsCubierta() {
        return esCubierta;
    }

    @Override
    public String toString() {
        return "Tarifa{" +
                "idTarifa=" + idTarifa +
                ", costoHora=" + costoHora +
                ", deporte='" + deporte + '\'' +
                ", fechaVigencia=" + fechaVigencia +
                ", esCubierta=" + esCubierta +
                '}';
    }
}
