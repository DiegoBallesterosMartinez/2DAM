import model.*;

import java.time.LocalDate;
import java.util.*;

public class Main {

    private static List<Planificador> planificador = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registrar tarea");
            System.out.println("2. Modificar tarea");
            System.out.println("3. Listar elementos");
            System.out.println("4. Completar tarea");
            System.out.println("5. Listar tareas completas");
            System.out.println("6. Listar tareas incompletas");
            System.out.println("7. Registrar lista");
            System.out.println("8. Añadir persona a una tarea");
            System.out.println("9. Añadir encargo a una tarea");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarTarea();
                case 2 -> modificarTarea();
                case 3 -> planificador.forEach(Planificador::mostrarDatos);
                case 4 -> completarTarea();
                case 5 -> planificador.stream()
                        .filter(e -> e instanceof Tareas t && t.isCompletada())
                        .forEach(Planificador::mostrarDatos);
                case 6 -> planificador.stream()
                        .filter(e -> e instanceof Tareas t && !t.isCompletada())
                        .forEach(Planificador::mostrarDatos);
                case 7 -> registrarLista();
                case 8 -> agregarPersona();
                case 9 -> agregarEncargo();
                case 10 -> eliminarTarea();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void registrarTarea() {
        System.out.println("¿Qué tipo de tarea deseas crear? (1 = Ocio, 2 = Trabajo)");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("Fecha (YYYY-MM-DD): ");
        String fechaStr = sc.nextLine();
        LocalDate fecha = LocalDate.parse(fechaStr);

        System.out.print("Prioridad (1=BAJA, 2=MEDIA, 3=ALTA): ");
        int p = sc.nextInt();
        sc.nextLine();
        Tareas.Prioridad prioridad = switch (p) {
            case 2 -> Tareas.Prioridad.MEDIA;
            case 3 -> Tareas.Prioridad.ALTA;
            default -> Tareas.Prioridad.BAJA;
        };

        if (tipo == 1) {
            System.out.print("Lugar: ");
            String lugar = sc.nextLine();
            planificador.add(new TareasOcio(id, titulo, descripcion, fecha, prioridad, lugar));
        } else {
            System.out.print("Empresa: ");
            String empresa = sc.nextLine();
            planificador.add(new TareasTrabajo(id, titulo, descripcion, fecha, prioridad, empresa));
        }
    }

    private static void registrarLista() {
        System.out.print("ID de la lista: ");
        int id = sc.nextInt();
        sc.nextLine();

        Lista lista = new Lista(id);

        System.out.println("Introduce elementos de la lista (escribe 'fin' para terminar):");
        String item;
        while (!(item = sc.nextLine()).equalsIgnoreCase("fin")) {
            lista.addElemento(item);
        }

        planificador.add(lista);
    }

    private static void modificarTarea() {
        System.out.print("Introduce el ID de la tarea a modificar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Tareas tarea = obtenerTareaPorId(id);
        if (tarea == null) {
            System.out.println("Tarea no encontrada");
            return;
        }

        System.out.println("¿Qué quieres modificar? (1=Titulo, 2=Descripción, 3=Fecha, 4=Prioridad)");
        int campo = sc.nextInt();
        sc.nextLine();

        switch (campo) {
            case 1 -> {
                System.out.print("Nuevo título: ");
                tarea.setTitulo(sc.nextLine());
            }
            case 2 -> {
                System.out.print("Nueva descripción: ");
                tarea.setDescripcion(sc.nextLine());
            }
            case 3 -> {
                System.out.print("Nueva fecha (YYYY-MM-DD): ");
                tarea.setFecha(LocalDate.parse(sc.nextLine()));
            }
            case 4 -> {
                System.out.print("Prioridad (1=BAJA, 2=MEDIA, 3=ALTA): ");
                int p = sc.nextInt();
                sc.nextLine();
                tarea.setPrioridad(
                        p == 2 ? Tareas.Prioridad.MEDIA :
                                p == 3 ? Tareas.Prioridad.ALTA :
                                        Tareas.Prioridad.BAJA
                );
            }
            default -> System.out.println("Opción no válida");
        }
    }

    private static void completarTarea() {
        System.out.print("Introduce el ID de la tarea a completar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Tareas tarea = obtenerTareaPorId(id);
        if (tarea != null) {
            tarea.setCompletada(true);
            System.out.println("Tarea marcada como completada.");
        } else {
            System.out.println("No se encontró una tarea con ese ID.");
        }
    }

    private static void agregarPersona() {
        System.out.print("ID de la tarea: ");
        int id = sc.nextInt();
        sc.nextLine();

        Tareas tarea = obtenerTareaPorId(id);
        if (tarea == null) {
            System.out.println("Tarea no encontrada");
            return;
        }

        System.out.print("Nombre de la persona: ");
        String persona = sc.nextLine();
        tarea.addPersona(persona);
    }

    private static void agregarEncargo() {
        System.out.print("ID de la tarea: ");
        int id = sc.nextInt();
        sc.nextLine();

        Tareas tarea = obtenerTareaPorId(id);
        if (tarea == null) {
            System.out.println("Tarea no encontrada");
            return;
        }

        System.out.print("Descripción del encargo: ");
        String encargo = sc.nextLine();
        tarea.addEncargo(encargo);
    }

    private static Tareas obtenerTareaPorId(int id) {
        for (Planificador e : planificador) {
            if (e instanceof Tareas t && t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    private static void eliminarTarea() {
        System.out.print("Introduce el ID de la tarea a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Planificador eliminar = null;
        for (Planificador e : planificador) {
            if (e instanceof Tareas t && t.getId() == id) {
                eliminar = e;
                break;
            }
        }

        if (eliminar != null) {
            planificador.remove(eliminar);
            System.out.println("Tarea eliminada con éxito.");
        } else {
            System.out.println("⚠No se encontró ninguna tarea con ese ID.");
        }
    }
}
