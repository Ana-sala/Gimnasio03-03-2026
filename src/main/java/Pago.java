public class Pago {

    private int id;
    private int idSocio;
    private String fechaPago;
    private double valor;
    private String metodoPago; // "EFECTIVO", "TARJETA", "TRANSFERENCIA"

    public Pago(int id, int idSocio, String fechaPago, double valor, String metodoPago) {
        this.id = id;
        this.idSocio = idSocio;
        this.fechaPago = fechaPago;
        this.valor = valor;
        this.metodoPago = metodoPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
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
        return "Pago{" +
                "id=" + id +
                ", idSocio=" + idSocio +
                ", fechaPago='" + fechaPago + '\'' +
                ", valor=" + valor +
                ", metodoPago='" + metodoPago + '\'' +
                '}';
    }
}
