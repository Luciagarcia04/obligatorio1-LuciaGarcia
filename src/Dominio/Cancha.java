package Dominio;

public class Cancha {
    private static int contador = 0;
    private final int idCancha;
    private String nombre;
    private String deporte;
    private boolean esCubierta;
    private int capacidad;
    private String estado;
    private String caracteristicas;

    public Cancha(String nombre, String deporte, boolean esCubierta, int capacidad, String caracteristicas) {
        this.idCancha = ++contador;
        this.nombre = nombre;
        this.deporte = deporte;
        this.esCubierta = esCubierta;
        this.capacidad = capacidad;
        this.caracteristicas = caracteristicas;
        this.estado = "DISPONIBLE";
    }

    public int getIdCancha() {
        return idCancha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public boolean isEsCubierta() {
        return esCubierta;
    }

    public void setEsCubierta(boolean esCubierta) {
        this.esCubierta = esCubierta;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cancha cancha = (Cancha) obj;
        // La igualdad se define por el ID
        return idCancha == cancha.idCancha;
    }

    @Override
    public String toString() {
        return "Cancha{" +
                "idCancha=" + idCancha +
                ", nombre='" + nombre + '\'' +
                ", deporte='" + deporte + '\'' +
                ", esCubierta=" + esCubierta +
                ", capacidad=" + capacidad +
                ", estado='" + estado + '\'' +
                ", caracteristicas='" + caracteristicas + '\'' +
                '}';
    }
}