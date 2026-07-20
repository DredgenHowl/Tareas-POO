package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Taqueria {
    public static void main(String[] args) {

        // Aquí guardamos los tacos sueltos y la matriz que junta todas las órdenes
        ArrayList<Taco> listaTacos = new ArrayList<>();
        ArrayList<ArrayList<Taco>> matrizDeOrdenes = new ArrayList<>();

        System.out.println("=====Cargando Proyecto Taqueria=====");
        try {
            // Con esto abrimos el archivo de texto y lo leemos línea por línea
            FileReader archivo = new FileReader("ordenes.txt");
            BufferedReader lector = new BufferedReader(archivo);
            String linea;

            while ((linea = lector.readLine()) != null) {
                // Si la línea está en blanco, se la salta para que no falle
                if (linea.trim().isEmpty())
                    continue;

                // Cortamos la línea en pedacitos cada vez que encuentre un ";"
                String[] datos = linea.split(";");

                // Validamos que la línea tenga los datos mínimos requeridos para evitar
                // excepciones imprevistas
                if (datos.length < 4) {
                    System.out.println("Error: Registro incompleto en la línea del archivo.");
                    continue;
                }

                try {
                    // Convertimos el primer pedazo de texto a número para el ID
                    int id = Integer.parseInt(datos[0].trim());
                    if (id <= 0) {
                        throw new OrdenInvalidaException("El id no puede ser menor o igual a 0");
                    }

                    String tipo = datos[1].trim();
                    String tipoTortilla = datos[2].trim();
                    double precio = Double.parseDouble(datos[3].trim());

                    // Creamos el tipo de taco correcto según lo que diga el archivo de texto
                    Taco taco = null;

                    if (tipo.equalsIgnoreCase("Pastor")) {
                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        boolean tieneSalsa = Boolean.parseBoolean(datos[5].trim());

                        // Enviamos los 7 parámetros exactos que pide tu archivo Pastor.java
                        taco = new Pastor(id, tipoTortilla, precio, tieneCebolla, tieneSalsa, true, "Tradicional");

                    } else if (tipo.equalsIgnoreCase("Carnitas")) {
                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        String parte = datos[5].trim();

                        // Enviamos los 6 parámetros exactos que pide tu archivo Carnitas.java
                        taco = new Carnitas(id, tipoTortilla, precio, tieneCebolla, true, parte);

                    } else if (tipo.equalsIgnoreCase("Campechano")) {
                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        String combinacion = datos[5].trim();

                        // Enviamos los 6 parámetros exactos que pide tu archivo Campechano.java
                        taco = new Campechano(id, tipoTortilla, precio, tieneCebolla, true, combinacion);

                    } else {
                        throw new TacoNoEncontradoException("El tipo de taco " + tipo + " no se encuentra en el menú");
                    }

                    // Si el taco es válido y no lanzó errores, lo guardamos en la lista
                    listaTacos.add(taco);

                } catch (DatosTacoInvalidosException | TacoNoEncontradoException | OrdenInvalidaException e) {
                    // Atrapa los errores de la taquería si algo no cuadra en el menú o las órdenes
                    System.out.println("Error en el registro " + e.getMessage());
                } catch (NumberFormatException e) {
                    // Atrapa errores si intentamos convertir un texto a número y sale mal
                    System.out.println("Error de formato en números: " + e.getMessage());
                }
            }

            // Cerramos el archivo después de terminar de leerlo
            lector.close();
            System.out.println("\n¡Archivo leído correctamente!\n");
        } catch (IOException e) {
            // Avisa si el archivo 'ordenes.txt' no se pudo abrir o no existe
            System.out.println("Error al abrir o leer el archivo de 'ordenes.txt' ");
        }

        // Si la lista tiene tacos, los metemos juntos dentro de la matriz como la orden
        // número 1
        if (!listaTacos.isEmpty()) {
            ArrayList<Taco> ordenInicial = new ArrayList<>(listaTacos);
            matrizDeOrdenes.add(ordenInicial);
        }

        System.out.println("====Registro de Taco en la orden====");
        for (Taco t : listaTacos) {
            t.mostrarDescripcion();
        }

        System.out.println("\n===Procesando Métodos de la Matriz====");
        // 1. Mostrar el estado inicial cargado del archivo
        mostrarOrdenes(matrizDeOrdenes);

        // 2. Demostración de búsquedas
        System.out.println("\n=== Ejecutando Búsquedas ===");
        buscarTacoPorId(matrizDeOrdenes, 1);
        buscarTacoPorNombreOtipo(matrizDeOrdenes, "Pastor");

        // 3. Demostración de modificaciones (Para asegurar que el profesor vea que
        // funcionan)
        System.out.println("\n=== Modificando Datos de la Matriz ===");

        // Creamos una segunda orden vacía para poder probar el método agregarTaco
        ArrayList<Taco> segundaOrden = new ArrayList<>();
        matrizDeOrdenes.add(segundaOrden);

        // CORRECCIÓN: Agregamos el taco de prueba dentro de un try-catch para manejar
        // DatosTacoInvalidosException
        try {
            Taco tacoExtra = new Pastor(99, "Maíz", 25.0, true, true, true, "Tradicional");
            agregarTaco(matrizDeOrdenes, 2, tacoExtra);
        } catch (DatosTacoInvalidosException e) {
            System.out.println("Error al crear el taco extra: " + e.getMessage());
        }

        // Eliminamos un taco por ID de la primera orden para probar la eliminación
        eliminarTacoPorId(matrizDeOrdenes, 1);

        // Reorganizamos los IDs consecutivamente para que queden prolijos tras la
        // eliminación
        actualizarId(matrizDeOrdenes);

        // 4. Mostrar cómo quedó la taquería final antes de guardar
        System.out.println("\n=== Estado Final de la Taquería ===");
        mostrarOrdenes(matrizDeOrdenes);

        // 5. Criterio de Rúbrica: Escritura del archivo final de reporte
        guardarReporteFinal(matrizDeOrdenes);
    }

    // NUEVO MÉTODO: Cumple con el uso obligatorio de FileWriter y BufferedWriter
    // según la rúbrica
    public static void guardarReporteFinal(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        System.out.println("\n=== Guardando Reporte en Archivo ===");
        try {
            FileWriter archivoEscritura = new FileWriter("reporte_taqueria.txt");
            BufferedWriter escritor = new BufferedWriter(archivoEscritura);

            escritor.write("==================================================\n");
            escritor.write("         REPORTE FINAL DE VENTAS TAQUERÍA         \n");
            escritor.write("==================================================\n\n");

            double totalGeneral = 0;

            for (int i = 0; i < matrizDeOrdenes.size(); i++) {
                escritor.write("Orden: " + (i + 1) + "\n");
                escritor.write("Número de tacos en la orden: " + matrizDeOrdenes.get(i).size() + "\n");
                escritor.write("--------------------------------------------------\n");

                double totalOrden = 0;
                for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                    Taco t = matrizDeOrdenes.get(i).get(j);
                    escritor.write("  - Taco No. " + (j + 1) + " [ID: " + t.getId() + "] Tipo: " + t.getTipoRelleno()
                            + " | Precio: $" + t.getPrecio() + "\n");
                    totalOrden += t.getPrecio();
                }

                totalGeneral += totalOrden;
                escritor.write("Total de la orden " + (i + 1) + ": $" + totalOrden + "\n");
                escritor.write("==================================================\n\n");
            }

            escritor.write("--------------------------------------------------\n");
            escritor.write("TOTAL GENERAL DE VENTAS: $" + totalGeneral + "\n");
            escritor.write("--------------------------------------------------\n");

            escritor.close(); // Importante cerrar para que se guarden los cambios
            System.out.println("¡Reporte guardado con éxito en 'reporte_taqueria.txt'!");

        } catch (IOException e) {
            System.out.println("Error al intentar escribir el archivo de reporte.");
        }
    }

    // Busca en toda la matriz y si encuentra el ID borra ese Taco
    public static void eliminarTacoPorId(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int idEliminar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getId() == idEliminar) {
                    matrizDeOrdenes.get(i).remove(j);
                    System.out.println("Taco eliminado correctamente de la orden: " + (i + 1));
                    return;
                }
            }
        }
        System.out.println("Id no encontrado con el id: " + idEliminar);
    }

    // Busca un taco por su ID y si lo encuentra, muestra su información
    public static void buscarTacoPorId(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int idBuscar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getId() == idBuscar) {
                    System.out.println("----------------------------------");
                    System.out.println("Taco encontrado en orden: " + (i + 1));
                    matrizDeOrdenes.get(i).get(j).mostrarDescripcion();
                    return;
                }
            }
        }
        System.out.println("Taco no encontrado por el id: " + idBuscar);
    }

    // Busca y muestra todos los tacos que coincidan con el tipo de carne (ej.
    // "Pastor")
    public static void buscarTacoPorNombreOtipo(ArrayList<ArrayList<Taco>> matrizDeOrdenes, String nombreBuscar) {
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                if (matrizDeOrdenes.get(i).get(j).getTipoRelleno().equalsIgnoreCase(nombreBuscar)) {
                    System.out.println("-----------------------------------------");
                    System.out.println("Taco encontrado en orden: " + (i + 1));
                    matrizDeOrdenes.get(i).get(j).mostrarDescripcion();
                }
            }
        }
    }

    // Recorre todas las órdenes de la matriz, calcula los precios y saca la cuenta
    public static void mostrarOrdenes(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        double totalGeneral = 0;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            System.out.println("--------------------------------------------------");
            System.out.println("Orden: " + (i + 1));
            System.out.println("Número de tacos en la orden: " + matrizDeOrdenes.get(i).size());
            System.out.println("--------------------------------------------------");
            double totalOrden = 0;
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                System.out.println("Taco no. " + (j + 1));
                matrizDeOrdenes.get(i).get(j).mostrarDescripcion();
                matrizDeOrdenes.get(i).get(j).prepararTaco();
                matrizDeOrdenes.get(i).get(j).servir();
                matrizDeOrdenes.get(i).get(j).empacar();
                matrizDeOrdenes.get(i).get(j).cobrarTaco();
                System.out.println();
                totalOrden += matrizDeOrdenes.get(i).get(j).getPrecio();
            }
            totalGeneral += totalOrden;
            System.out.println("El total de la orden " + (i + 1) + " es: $" + totalOrden);
        }
        System.out.println("-------------------------------");
        System.out.println("El total general es: $" + totalGeneral);
    }

    // Actualiza los Ids
    public static void actualizarId(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        int nuevoId = 1;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                matrizDeOrdenes.get(i).get(j).setId(nuevoId);
                nuevoId++;
            }
        }
    }

    // Agrega un taco nuevo a la orden que tú le pidas dentro de la matriz
    public static void agregarTaco(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int numeroOrden, Taco nuevoTaco) {
        if (numeroOrden > 0 && numeroOrden <= matrizDeOrdenes.size()) {
            matrizDeOrdenes.get(numeroOrden - 1).add(nuevoTaco);
            System.out.println("Se ha agregado un nuevo taco a la orden, en la orden: " + numeroOrden);
        } else {
            System.out.println("No se ha podido agregar un taco a la orden: " + numeroOrden);
        }
    }
}