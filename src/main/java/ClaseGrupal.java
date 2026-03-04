public class ClaseGrupal {
    private int id;
    private String nombreClase;
    private String horario;
    private int cupoMaximo;
    private int idEntrenador;

    public ClaseGrupal(int id, String nombreClase, String horario, int cupoMaximo, int idEntrenador) {
        this.id = id;
        this.nombreClase = nombreClase;
        this.horario = horario;
        this.cupoMaximo = cupoMaximo;
        this.idEntrenador = idEntrenador;
    }

    public int getIdEntrenador() {
        return idEntrenador;
    }

    public void setIdEntrenador(int idEntrenador) {
        this.idEntrenador = idEntrenador;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public void setNombreClase(String nombreClase) {
        this.nombreClase = nombreClase;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "ClaseGrupal{" +
                "id=" + id +
                ", nombreClase='" + nombreClase + '\'' +
                ", horario='" + horario + '\'' +
                ", cupoMaximo=" + cupoMaximo +
                ", idEntrenador=" + idEntrenador +
                '}';
    }
}
