import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {

    static List<Participante> listaParticipantes = new ArrayList<>();

    static Set<String> idsRegistrados   = new HashSet<>();

    static Set<String> correosRegistrados = new HashSet<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc = 0;

        do {
            System.out.println("\n-- SISTEMA REGISTRO TORNEO ESFOT --");
            System.out.println("1. Registrar participante");
            System.out.println("2. Buscar participante");
            System.out.println("3. Actualizar participante");
            System.out.println("4. Eliminar participante");
            System.out.println("5. Mostrar participantes");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");

            try {
                opc = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
                continue;
            }

            switch (opc) {
                case 1: registrarParticipante(sc);
                break;
                case 2: buscarParticipante(sc);
                break;
                case 3: actualizarParticipante(sc);
                break;
                case 4: eliminarParticipante(sc);
                break;
                case 5: mostrarParticipantes();
                break;
                case 6: System.out.println("Saliendo del sistema...");
                break;
                default: System.out.println("Opcion no valida.");
            }

        } while (opc != 6);

        sc.close();
    }

    static void registrarParticipante(Scanner sc) {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine().trim());

            System.out.print("ID (max 5 chars): ");
            String id = sc.nextLine().trim();

            if (idsRegistrados.contains(id)) {
                System.out.println("Ya existe un participante con ese ID.");
                return;
            }

            System.out.print("Correo: ");
            String correo = sc.nextLine().trim().toLowerCase();

            if (correosRegistrados.contains(correo)) {
                System.out.println("Ya existe un participante con ese correo.");
                return;
            }

            System.out.print("Tipo (1=Jugador, 2=Profesional): ");
            int tipo = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Victorias: ");
            int v = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Derrotas: ");
            int d = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Total partidas: ");
            int t = Integer.parseInt(sc.nextLine().trim());

            Participante p;
            if (tipo == 2) {
                p = new JugadorProfesional(nombre, edad, id, correo, v, d, t);
            } else {
                p = new Jugador(nombre, edad, id, correo, v, d, t);
            }

            listaParticipantes.add(p);
            idsRegistrados.add(id);
            correosRegistrados.add(correo);
            System.out.println("Participante registrado con exito.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void buscarParticipante(Scanner sc) {
        System.out.print("Ingrese el ID a buscar: ");
        String id = sc.nextLine().trim();

        if (!idsRegistrados.contains(id)) {
            System.out.println("No se encontro ningun participante con ese ID.");
            return;
        }

        for (Participante p : listaParticipantes) {
            if (p.getIdJugador().equals(id)) {
                p.mostrarResultados();
                return;
            }
        }
    }

    static void actualizarParticipante(Scanner sc) {
        System.out.print("Ingrese el ID del participante a actualizar: ");
        String id = sc.nextLine().trim();

        for (Participante p : listaParticipantes) {
            if (p.getIdJugador().equals(id)) {
                try {
                    System.out.print("Nuevo nombre (" + p.getNombre() + "): ");
                    String nombre = sc.nextLine().trim();
                    if (!nombre.isEmpty()) p.setNombre(nombre);

                    System.out.print("Nueva edad (" + p.getEdad() + "): ");
                    String edadStr = sc.nextLine().trim();
                    if (!edadStr.isEmpty()) p.setEdad(Integer.parseInt(edadStr));

                    System.out.print("Nuevo correo (" + p.getCorreo() + "): ");
                    String correo = sc.nextLine().trim();
                    if (!correo.isEmpty()) p.setCorreo(correo);

                    System.out.println("Participante actualizado.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                return;
            }
        }
        System.out.println("No se encontro participante con ese ID.");
    }

    static void eliminarParticipante(Scanner sc) {
        System.out.print("Ingrese el ID a eliminar: ");
        String id = sc.nextLine().trim();

        Participante encontrado = null;
        for (Participante p : listaParticipantes) {
            if (p.getIdJugador().equals(id)) {
                encontrado = p;
                break;
            }
        }

        if (encontrado != null) {
            listaParticipantes.remove(encontrado);
            idsRegistrados.remove(id);
            correosRegistrados.remove(encontrado.getCorreo()); // se borra del Set
            System.out.println("Participante eliminado.");
        } else {
            System.out.println("No se encontro participante con ese ID.");
        }
    }

    static void mostrarParticipantes() {
        if (listaParticipantes.isEmpty()) {
            System.out.println("No hay participantes registrados.");
            return;
        }
        System.out.println("\n=== LISTA DE PARTICIPANTES ===");
        for (Participante p : listaParticipantes) {
            p.mostrarResultados();
            System.out.println("------------------------------");
        }
    }
}