import java.io.*;
import java.util.HashMap;
import java.util.Map;

class AddressBook {
    // HashMap donde la llave es el número y el valor es el nombre
    private Map<String, String> contactos;
    private final String nombreArchivo = "contactos.csv";

    public AddressBook() {
        contactos = new HashMap<>();
    }

    // Cargar los contactos del archivo CSV
    public void load() {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            System.out.println("No se encontró un archivo previo. Se creará uno nuevo al guardar.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 2) {
                    contactos.put(partes[0].trim(), partes[1].trim());
                }
            }
            System.out.println("Contactos cargados exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Guardar los cambios en el archivo CSV
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (Map.Entry<String, String> entry : contactos.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Mostrar los contactos
    public void list() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        System.out.println("Contactos:");
        for (Map.Entry<String, String> entry : contactos.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Crear un nuevo contacto (con funcionalidad extra: validación de existencia)
    public void create(String numero, String nombre) {
        if (contactos.containsKey(numero)) {
            System.out.println("¡Aviso! El número ya existe. Actualizando el nombre del contacto.");
        }
        contactos.put(numero, nombre);
        save();
        System.out.println("Contacto guardado correctamente.");
    }

    // Borrar un contacto
    public void delete(String numero) {
        if (contactos.containsKey(numero)) {
            contactos.remove(numero);
            save();
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("Error: El número telefónico no existe en la agenda.");
        }
    }
}