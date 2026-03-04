public class Reserva {
    private int id;
    private int idSocio;
    private int idClase;
    private String fechaReserva;
    private String estado; // "ACTIVA" o "CANCELADA"

    public Reserva(int id, int idSocio, int idClase, String fechaReserva, String estado) {
        this.id = id;
        this.idSocio = idSocio;
        this.idClase = idClase;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(String fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public int getIdClase() {
        return idClase;
    }

    public void setIdClase(int idClase) {
        this.idClase = idClase;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "id=" + id +
                ", idSocio=" + idSocio +
                ", idClase=" + idClase +
                ", fechaReserva='" + fechaReserva + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
