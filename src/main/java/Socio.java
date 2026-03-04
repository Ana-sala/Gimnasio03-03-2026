public class Socio {

        private int id;
        private String nombre;
        private String documento;
        private String telefono;
        private String correo;
        private String fechaRegistro; // simple (String)

        public Socio(int id, String nombre, String documento, String telefono, String correo, String fechaRegistro) {
            this.id = id;
            this.nombre = nombre;
            this.documento = documento;
            this.telefono = telefono;
            this.correo = correo;
            this.fechaRegistro = fechaRegistro;
        }

        public String getFechaRegistro() {
            return fechaRegistro;
        }

        public void setFechaRegistro(String fechaRegistro) {
            this.fechaRegistro = fechaRegistro;
        }

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getTelefono() {
            return telefono;
        }

        public void setTelefono(String telefono) {
            this.telefono = telefono;
        }

        public String getDocumento() {
            return documento;
        }

        public void setDocumento(String documento) {
            this.documento = documento;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

    @Override
    public String toString() {
        return "Socio{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", documento='" + documento + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", fechaRegistro='" + fechaRegistro + '\'' +
                '}';
    }
}
