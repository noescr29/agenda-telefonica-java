import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AddressBook agenda = new AddressBook();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        // Cargar contactos al iniciar
        agenda.load();

        while (opcion != 4) {
            System.out.println("\n--- MENÚ AGENDA TELEFÓNICA ---");
            System.out.println("1. Mostrar contactos (list)");
            System.out.println("2. Crear nuevo contacto (create)");
            System.out.println("3. Borrar contacto (delete)");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            // Validación para evitar errores si el usuario ingresa letras
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    agenda.list();
                    break;
                case 2:
                    System.out.print("Ingresa el número telefónico: ");
                    String numero = scanner.nextLine();
                    System.out.print("Ingresa el nombre del contacto: ");
                    String nombre = scanner.nextLine();
                    agenda.create(numero, nombre);
                    break;
                case 3:
                    System.out.print("Ingresa el número telefónico a eliminar: ");
                    String numeroEliminar = scanner.nextLine();
                    agenda.delete(numeroEliminar);
                    break;
                case 4:
                    System.out.println("Cerrando la agenda. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
        scanner.close();
    }
}