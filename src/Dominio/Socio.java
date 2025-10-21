package Dominio;

import java.time.LocalDate;

public class Socio {
    private final int idSocio;
    private static int contador = 0;
    private String nombre;
    private String apePaterno;
    private String apeMaterno;
    private String ci;
    private LocalDate fchNacimiento;
    private String telefono;
    private String pais;

    public Socio(String nombre, String apePaterno, String ci, LocalDate fchNacimiento, String telefono, String pais) {
        this.idSocio = ++contador;
        this.nombre = nombre;
        this.apePaterno = apePaterno;
        this.apeMaterno = "";
        this.ci = ci;
        this.fchNacimiento = fchNacimiento;
        this.telefono = telefono;
        this.pais = pais;

    }

    public int getIdSocio() {
        return idSocio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApePaterno() {
        return apePaterno;
    }

    public void setApePaterno(String apePaterno) {
        this.apePaterno = apePaterno;
    }

    public String getApeMaterno() {
        return apeMaterno;
    }

    public void setApeMaterno(String apeMaterno) {
        this.apeMaterno = apeMaterno;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public LocalDate getFchNacimiento() {
        return fchNacimiento;
    }

    public void setFchNacimiento(LocalDate fchNacimiento) {
        this.fchNacimiento = fchNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getNombreCompleto() { return nombre + " " + apePaterno + (apeMaterno.isEmpty() ? "" : " " + apeMaterno); }

    @Override
    public String toString() {
        return "Socio{" +
                "idSocio=" + idSocio +
                ", nombre='" + nombre + '\'' +
                ", apePaterno='" + apePaterno + '\'' +
                ", apeMaterno='" + apeMaterno + '\'' +
                ", ci='" + ci + '\'' +
                ", fchNacimiento=" + fchNacimiento +
                ", telefono='" + telefono + '\'' +
                ", pais='" + pais + '\'' +
                '}';
    }
}