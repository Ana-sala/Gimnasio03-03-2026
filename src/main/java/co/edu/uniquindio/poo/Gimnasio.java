package co.edu.uniquindio.poo;
import java.util.ArrayList;
import java.util.Scanner;

public class Gimnasio {


    static ArrayList<Socio> socios = new ArrayList<>();
    static ArrayList<Entrenador> entrenadores = new ArrayList<>();
    static ArrayList<Membresia> membresias = new ArrayList<>();
    static ArrayList<ClaseGrupal> clases = new ArrayList<>();
    static ArrayList<Reserva> reservas = new ArrayList<>();
    static ArrayList<Pago> pagos = new ArrayList<>();


    static int nextSocioId = 1;
    static int nextEntrenadorId = 1;
    static int nextMembresiaId = 1;
    static int nextClaseId = 1;
    static int nextReservaId = 1;
    static int nextPagoId = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== GIMNASIO ===");
            System.out.println("1. Registrar socio");
            System.out.println("2. Registrar entrenador");
            System.out.println("3. Crear clase grupal");
            System.out.println("4. Asignar/Registrar membresía a socio");
            System.out.println("5. Reservar cupo en clase");
            System.out.println("6. Registrar pago");
            System.out.println("7. Ver clases");
            System.out.println("8. Ver reservas por clase");
            System.out.println("9. Ver socios con membresía VENCIDA");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> registrarSocio(sc);
                case 2 -> registrarEntrenador(sc);
                case 3 -> crearClase(sc);
                case 4 -> registrarMembresia(sc);
                case 5 -> reservarCupo(sc);
                case 6 -> registrarPago(sc);
                case 7 -> verClases();
                case 8 -> verReservasPorClase(sc);
                case 9 -> verMembresiasVencidas();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }



    static void registrarSocio(Scanner sc) {
        System.out.println("\n--- Registrar Socio ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Documento: ");
        String doc = sc.nextLine();
        System.out.print("Teléfono: ");
        String tel = sc.nextLine();
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Fecha registro (ej 2026-03-03): ");
        String fechaReg = sc.nextLine();

        Socio s = new Socio(nextSocioId++, nombre, doc, tel, correo, fechaReg);
        socios.add(s);
        System.out.println(" Socio registrado con ID: " + s.getId());
    }

    static void registrarEntrenador(Scanner sc) {
        System.out.println("\n--- Registrar Entrenador ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String esp = sc.nextLine();
        System.out.print("Teléfono: ");
        String tel = sc.nextLine();

        Entrenador e = new Entrenador(nextEntrenadorId++, nombre, esp, tel);
        entrenadores.add(e);
        System.out.println(" Entrenador registrado con ID: " + e.getId());
    }

    static void crearClase(Scanner sc) {
        System.out.println("\n--- Crear Clase ---");

        if (entrenadores.isEmpty()) {
            System.out.println("No hay entrenadores. Registra uno primero.");
            return;
        }

        listarEntrenadores();
        System.out.print("ID del entrenador: ");
        int idEnt = leerEntero(sc);

        Entrenador e = buscarEntrenador(idEnt);
        if (e == null) {
            System.out.println(" Entrenador no encontrado.");
            return;
        }

        System.out.print("Nombre de la clase (Yoga/Spinning...): ");
        String nombreClase = sc.nextLine();
        System.out.print("Horario (ej Lunes 6pm): ");
        String horario = sc.nextLine();
        System.out.print("Cupo máximo: ");
        int cupo = leerEntero(sc);

        ClaseGrupal c = new ClaseGrupal(nextClaseId++, nombreClase, horario, cupo, idEnt);
        clases.add(c);

        System.out.println(" Clase creada con ID: " + c.getId());
    }

    static void registrarMembresia(Scanner sc) {
        System.out.println("\n--- Registrar Membresía ---");

        if (socios.isEmpty()) {
            System.out.println(" No hay socios. Registra un socio primero.");
            return;
        }

        listarSocios();
        System.out.print("ID del socio: ");
        int idSocio = leerEntero(sc);

        Socio s = buscarSocio(idSocio);
        if (s == null) {
            System.out.println("Socio no encontrado.");
            return;
        }

        System.out.print("Tipo (mensual/trimestral...): ");
        String tipo = sc.nextLine();
        System.out.print("Fecha inicio (YYYY-MM-DD): ");
        String inicio = sc.nextLine();
        System.out.print("Fecha fin (YYYY-MM-DD): ");
        String fin = sc.nextLine();
        System.out.print("Precio: ");
        double precio = leerDouble(sc);

        // estado como texto:
        String estado = "ACTIVA";

        Membresia m = new Membresia(nextMembresiaId++, idSocio, tipo, inicio, fin, precio, estado);
        membresias.add(m);

        System.out.println("Membresía registrada con ID: " + m.getId() + " para " + s.getNombre());
    }

    static void reservarCupo(Scanner sc) {
        System.out.println("\n--- Reservar Cupo ---");

        if (socios.isEmpty() || clases.isEmpty()) {
            System.out.println(" Debes tener socios y clases registradas.");
            return;
        }

        listarSocios();
        System.out.print("ID del socio: ");
        int idSocio = leerEntero(sc);

        if (buscarSocio(idSocio) == null) {
            System.out.println("Socio no encontrado.");
            return;
        }

        listarClases();
        System.out.print("ID de la clase: ");
        int idClase = leerEntero(sc);

        ClaseGrupal c = buscarClase(idClase);
        if (c == null) {
            System.out.println("❌ Clase no encontrada.");
            return;
        }

        int activas = contarReservasActivasDeClase(idClase);
        if (activas >= c.getCupoMaximo()) {
            System.out.println("❌ No hay cupos disponibles para esta clase.");
            return;
        }

        System.out.print("Fecha de reserva (YYYY-MM-DD): ");
        String fecha = sc.nextLine();

        Reserva r = new Reserva(nextReservaId++, idSocio, idClase, fecha, "ACTIVA");
        reservas.add(r);

        System.out.println("✅ Reserva creada. ID: " + r.getId());
    }

    static void registrarPago(Scanner sc) {
        System.out.println("\n--- Registrar Pago ---");

        if (socios.isEmpty()) {
            System.out.println("❌ No hay socios.");
            return;
        }

        listarSocios();
        System.out.print("ID del socio: ");
        int idSocio = leerEntero(sc);

        if (buscarSocio(idSocio) == null) {
            System.out.println("❌ Socio no encontrado.");
            return;
        }

        System.out.print("Fecha de pago (YYYY-MM-DD): ");
        String fecha = sc.nextLine();
        System.out.print("Valor: ");
        double valor = leerDouble(sc);
        System.out.print("Método (EFECTIVO/TARJETA/TRANSFERENCIA): ");
        String metodo = sc.nextLine().toUpperCase();

        Pago p = new Pago(nextPagoId++, idSocio, fecha, valor, metodo);
        pagos.add(p);

        System.out.println("✅ Pago registrado con ID: " + p.getId());
    }

    static void verClases() {
        System.out.println("\n--- Clases ---");
        if (clases.isEmpty()) {
            System.out.println("No hay clases.");
            return;
        }

        for (ClaseGrupal c : clases) {
            Entrenador e = buscarEntrenador(c.getIdEntrenador());
            String nombreEnt = (e != null) ? e.getNombre() : "Desconocido";
            int activas = contarReservasActivasDeClase(c.getId());

            System.out.println("ID: " + c.getId()
                    + " | " + c.getNombreClase()
                    + " | " + c.getHorario()
                    + " | Cupo: " + activas + "/" + c.getCupoMaximo()
                    + " | Entrenador: " + nombreEnt);
        }
    }

    static void verReservasPorClase(Scanner sc) {
        System.out.println("\n--- Reservas por Clase ---");
        if (clases.isEmpty()) {
            System.out.println("No hay clases.");
            return;
        }

        listarClases();
        System.out.print("ID de la clase: ");
        int idClase = leerEntero(sc);

        boolean hay = false;
        for (Reserva r : reservas) {
            if (r.getIdClase() == idClase) {
                Socio s = buscarSocio(r.getIdSocio());
                String nombreSocio = (s != null) ? s.getNombre() : "Desconocido";
                System.out.println("Reserva ID: " + r.getId()
                        + " | Socio: " + nombreSocio
                        + " | Fecha: " + r.getFechaReserva()
                        + " | Estado: " + r.getEstado());
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay reservas para esa clase.");
    }

    static void verMembresiasVencidas() {
        System.out.println("\n--- Membresías VENCIDAS ---");
        boolean hay = false;

        for (Membresia m : membresias) {
            if (m.getEstado().equalsIgnoreCase("VENCIDA")) {
                Socio s = buscarSocio(m.getIdSocio());
                String nombreSocio = (s != null) ? s.getNombre() : "Desconocido";
                System.out.println("Membresía ID: " + m.getId()
                        + " | Socio: " + nombreSocio
                        + " | Tipo: " + m.getTipo()
                        + " | Fin: " + m.getFechaFin());
                hay = true;
            }
        }

        if (!hay) System.out.println("No hay membresías vencidas registradas (según el campo estado).");
    }

    // ===== UTILIDADES =====

    static int contarReservasActivasDeClase(int idClase) {
        int count = 0;
        for (Reserva r : reservas) {
            if (r.getIdClase() == idClase && r.getEstado().equalsIgnoreCase("ACTIVA")) {
                count++;
            }
        }
        return count;
    }

    static Socio buscarSocio(int id) {
        for (Socio s : socios) if (s.getId() == id) return s;
        return null;
    }

    static Entrenador buscarEntrenador(int id) {
        for (Entrenador e : entrenadores) if (e.getId() == id) return e;
        return null;
    }

    static ClaseGrupal buscarClase(int id) {
        for (ClaseGrupal c : clases) if (c.getId() == id) return c;
        return null;
    }

    static void listarSocios() {
        System.out.println("\nSocios:");
        for (Socio s : socios) {
            System.out.println("ID: " + s.getId() + " | " + s.getNombre() + " | Doc: " + s.getDocumento());
        }
    }

    static void listarEntrenadores() {
        System.out.println("\nEntrenadores:");
        for (Entrenador e : entrenadores) {
            System.out.println("ID: " + e.getId() + " | " + e.getNombre() + " | " + e.getEspecialidad());
        }
    }

    static void listarClases() {
        System.out.println("\nClases:");
        for (ClaseGrupal c : clases) {
            System.out.println("ID: " + c.getId() + " | " + c.getNombreClase() + " | " + c.getHorario()
                    + " | CupoMax: " + c.getCupoMaximo());
        }
    }

    static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("❌ Escribe un número válido: ");
            }
        }
    }

    static double leerDouble(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim().replace(",", ".");
                return Double.parseDouble(s);
            } catch (Exception e) {
                System.out.print("❌ Escribe un número válido: ");
            }
        }
    }
}