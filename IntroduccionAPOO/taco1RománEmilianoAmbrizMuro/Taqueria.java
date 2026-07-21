package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

// Traemos las herramientas de Java para manejar listas y leer/guardar archivos de texto
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Taqueria {

    public static void main(String[] args) {

        // Aquí guardamos todas las órdenes. Es una lista de listas: la principal son
        // las órdenes y las de adentro son los tacos de cada orden
        ArrayList<ArrayList<Taco>> matrizDeOrdenes = new ArrayList<>();

        System.out.println("===== Iniciando Proyecto Taqueria =====");

        // Primero nos aseguramos de crear el archivo ordenes.txt con datos de prueba
        // antes de leerlo
        crearArchivoOrdenesObligatorio();

        // Leemos el archivo texto para cargar las órdenes guardadas a la memoria
        try {
            FileReader archivo = new FileReader("ordenes.txt");
            BufferedReader lector = new BufferedReader(archivo);
            String linea;

            // Recorremos el archivo renglón por renglón
            while ((linea = lector.readLine()) != null) {
                // Si la línea está vacía, nos la saltamos
                if (linea.trim().isEmpty())
                    continue;

                // Separamos los datos de cada taco buscando los puntos y comas (;)
                String[] datos = linea.split(";");

                // Si no vienen los datos completos, nos saltamos esa línea para evitar fallas
                if (datos.length < 6) {
                    System.out.println("Error: Registro incompleto en el archivo de órdenes.");
                    continue;
                }

                try {
                    // Convertimos lo que viene en texto a números o verdadero/falso
                    int numOrden = Integer.parseInt(datos[0].trim());
                    int id = Integer.parseInt(datos[1].trim());
                    String tipo = datos[2].trim();
                    String tipoTortilla = datos[3].trim();
                    double precio = Double.parseDouble(datos[4].trim());
                    boolean tieneCebolla = Boolean.parseBoolean(datos[5].trim());

                    if (numOrden <= 0) {
                        throw new OrdenInvalidaException("El número de orden debe ser mayor a 0");
                    }

                    // Preparamos los espacios dentro de la lista si la orden todavía no existe
                    while (matrizDeOrdenes.size() < numOrden) {
                        matrizDeOrdenes.add(new ArrayList<Taco>());
                    }

                    Taco taco = null;

                    // Creamos el tipo de taco que corresponda según la tercera columna
                    if (tipo.equalsIgnoreCase("Pastor")) {
                        boolean tieneSalsa = Boolean.parseBoolean(datos[6].trim());
                        taco = new Pastor(id, tipoTortilla, precio, tieneCebolla, tieneSalsa, true, "Tradicional");
                    } else if (tipo.equalsIgnoreCase("Carnitas")) {
                        String parte = datos[6].trim();
                        taco = new Carnitas(id, tipoTortilla, precio, tieneCebolla, true, parte);
                    } else if (tipo.equalsIgnoreCase("Campechano")) {
                        String combinacion = datos[6].trim();
                        taco = new Campechano(id, tipoTortilla, precio, tieneCebolla, true, combinacion);
                    } else {
                        throw new TacoNoEncontradoException("El tipo de taco " + tipo + " no existe.");
                    }

                    // Guardamos el taco en su respectiva orden (restamos 1 porque las listas
                    // empiezan en 0)
                    matrizDeOrdenes.get(numOrden - 1).add(taco);

                } catch (DatosTacoInvalidosException | TacoNoEncontradoException | OrdenInvalidaException e) {
                    System.out.println("Error procesando registro: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Error de formato numérico en línea: " + e.getMessage());
                }
            }
            lector.close(); // Cerramos el lector para liberar memoria
            System.out.println("¡Órdenes reconstruidas desde el archivo con éxito!\n");

        } catch (IOException e) {
            System.out.println("Error crítico al leer el archivo 'ordenes.txt'");
        }

        // Mostramos las órdenes tal cual se leyeron del archivo
        System.out.println("==== Órdenes Cargadas en la Matriz ====");
        mostrarOrdenes(matrizDeOrdenes);

        // Pruebas de funcionamiento para buscar, agregar, eliminar y reordenar
        System.out.println("\n=== Ejecutando Búsquedas y Modificaciones ===");
        buscarTacoPorId(matrizDeOrdenes, 2);

        // Agregamos un taco extra a la segunda orden
        try {
            Taco tacoExtra = new Pastor(99, "Maíz", 35.0, true, true, true, "Especial");
            agregarTaco(matrizDeOrdenes, 2, tacoExtra);
        } catch (DatosTacoInvalidosException e) {
            System.out.println("No se pudo agregar el taco: " + e.getMessage());
        }

        // Borramos el taco 1 y reacomodamos los IDs para que queden seguidos (1, 2,
        // 3...)
        eliminarTacoPorId(matrizDeOrdenes, 1);
        actualizarId(matrizDeOrdenes);

        // Imprimimos el resultado final de la taquería y guardamos el reporte en un
        // archivo
        System.out.println("\n=== Estado Final de la Taquería ===");
        mostrarOrdenes(matrizDeOrdenes);

        guardarReporteFinal(matrizDeOrdenes);
    }

    // Método para crear el archivo ordenes.txt con algunos tacos de ejemplo
    public static void crearArchivoOrdenesObligatorio() {
        try {
            FileWriter archivoEscritura = new FileWriter("ordenes.txt");
            BufferedWriter escritor = new BufferedWriter(archivoEscritura);

            // Escribimos tacos con el formato:
            // NumOrden;ID;Tipo;Tortilla;Precio;Cebolla;Extra
            escritor.write("1;1;Pastor;Maíz;25.0;true;true\n");
            escritor.write("1;2;Carnitas;Maíz;30.0;false;Maciza\n");
            escritor.write("2;3;Campechano;Harina;45.0;true;Chorizo-Bistec\n");
            escritor.write("2;4;Pastor;Maíz;25.0;false;false\n");

            escritor.close();
            System.out.println("¡Archivo obligatorio 'ordenes.txt' creado exitosamente!");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo obligatorio de órdenes.");
        }
    }

    // Imprime todas las órdenes en consola con sus tacos y hace la suma de la
    // cuenta
    public static void mostrarOrdenes(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        double totalGeneral = 0;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            System.out.println("--------------------------------------------------");
            System.out.println("Orden número: " + (i + 1));
            System.out.println("Cantidad de tacos: " + matrizDeOrdenes.get(i).size());
            System.out.println("--------------------------------------------------");
            double totalOrden = 0;
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                Taco t = matrizDeOrdenes.get(i).get(j);
                t.mostrarDescripcion();
                totalOrden += t.getPrecio();
            }
            totalGeneral += totalOrden;
            System.out.println("Total de la Orden " + (i + 1) + ": $" + totalOrden);
        }
        System.out.println("--------------------------------------------------");
        System.out.println("TOTAL ACUMULADO GENERAL: $" + totalGeneral);
    }

    // Busca un taco por su ID y lo elimina de la orden
    public static void eliminarTacoPorId(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int idEliminar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getId() == idEliminar) {
                    matrizDeOrdenes.get(i).remove(j);
                    System.out.println("Taco con ID " + idEliminar + " eliminado de la orden " + (i + 1));
                    return;
                }
            }
        }
        System.out.println("No se encontró el ID a eliminar: " + idEliminar);
    }

    // Revisa todas las órdenes para encontrar un taco por su ID y mostrar su info
    public static void buscarTacoPorId(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int idBuscar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getId() == idBuscar) {
                    System.out.println("Taco encontrado en la orden " + (i + 1) + ":");
                    matrizDeOrdenes.get(i).get(j).mostrarDescripcion();
                    return;
                }
            }
        }
        System.out.println("Taco no encontrado con ID: " + idBuscar);
    }

    // Busca y muestra todos los tacos que coincidan con un relleno (ejemplo:
    // Pastor)
    public static void buscarTacoPorNombreOtipo(ArrayList<ArrayList<Taco>> matrizDeOrdenes, String nombreBuscar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getTipoRelleno().equalsIgnoreCase(nombreBuscar)) {
                    matrizDeOrdenes.get(i).get(j).mostrarDescripcion();
                }
            }
        }
    }

    // Vuelve a numerar los IDs de los tacos en orden (1, 2, 3...) para no dejar
    // huecos al borrar
    public static void actualizarId(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        int nuevoId = 1;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                matrizDeOrdenes.get(i).get(j).setId(nuevoId++);
            }
        }
    }

    // Mete un taco nuevo al final de la orden elegida
    public static void agregarTaco(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int numeroOrden, Taco nuevoTaco) {
        if (numeroOrden > 0 && numeroOrden <= matrizDeOrdenes.size()) {
            matrizDeOrdenes.get(numeroOrden - 1).add(nuevoTaco);
            System.out.println("Taco agregado a la orden " + numeroOrden);
        } else {
            System.out.println("La orden " + numeroOrden + " no existe en la matriz.");
        }
    }

    // Genera el archivo reporte_taqueria.txt con el desglose de ventas y el total
    // final
    public static void guardarReporteFinal(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        try {
            FileWriter archivoEscritura = new FileWriter("reporte_taqueria.txt");
            BufferedWriter escritor = new BufferedWriter(archivoEscritura);
            escritor.write("=== REPORTE DE CIERRE DE CAJA ===\n");
            double granTotal = 0;
            for (int i = 0; i < matrizDeOrdenes.size(); i++) {
                escritor.write("Orden " + (i + 1) + "\n");
                double subTotal = 0;
                for (Taco t : matrizDeOrdenes.get(i)) {
                    escritor.write("  - " + t.getTipoRelleno() + " ($" + t.getPrecio() + ")\n");
                    subTotal += t.getPrecio();
                }
                escritor.write("Total Orden: $" + subTotal + "\n\n");
                granTotal += subTotal;
            }
            escritor.write("TOTAL DE VENTAS NETAS: $" + granTotal + "\n");
            escritor.close();
            System.out.println("Reporte final guardado en 'reporte_taqueria.txt'");
        } catch (IOException e) {
            System.out.println("Error al generar el reporte final escrito.");
        }
    }
}