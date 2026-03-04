public class Membresia {
    private int id;
    private int idSocio;
    private String tipo;       // mensual, trimestral...
    private String fechaInicio;
    private String fechaFin;
    private double precio;
    private String estado;     // "ACTIVA" o "VENCIDA" (String)

    public Membresia(int id, int idSocio, String tipo, String fechaInicio, String fechaFin, double precio, String estado) {
        this.id = id;
        this.idSocio = idSocio;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precio = precio;
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
        return "Membresia{" +
                "id=" + id +
                ", idSocio=" + idSocio +
                ", tipo='" + tipo + '\'' +
                ", fechaInicio='" + fechaInicio + '\'' +
                ", fechaFin='" + fechaFin + '\'' +
                ", precio=" + precio +
                ", estado='" + estado + '\'' +
                '}';
    }


}
