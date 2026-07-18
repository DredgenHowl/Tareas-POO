package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Taqueria {
    public static void main(String[] args) throws DatosTacoInvalidosException {

        // Lista para almacenar todos los tacos que se lean del archivo
        ArrayList<Taco> listaTacos = new ArrayList<>();
        ArrayList<ArrayList<Taco>> matrizDeOrdenes = new ArrayList<>();

        System.out.println("=====Cargando Proyecto Taqueria=====");
        try {

            // Abrir y Leer el archivo
            FileReader archivo = new FileReader("ordenes.txt");
            BufferedReader lector = new BufferedReader(archivo);
            String linea;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;

                // separamos la cadena cada que encuetra ";"
                String[] datos = linea.split(";");

                try {

                    // Validar el ID, debe de ser un numero entero valido
                    int id = Integer.parseInt(datos[0].trim());
                    if (id <= 0) {
                        throw new OrdenInvalidaException("El id no puede ser menor a 0");
                    }

                    String tipo = datos[1].trim();
                    String tipoTortilla = datos[2].trim();
                    double precio = Double.parseDouble(datos[3].trim());

                    // Procesar según el taco (Polímorfismo)
                    Taco taco = null;
                    if (tipo.equalsIgnoreCase("Pastor")) {

                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        boolean tieneSalsa = Boolean.parseBoolean(datos[5].trim());
                        taco = new Pastor(id, tipoTortilla, precio, tieneCebolla, tieneSalsa, true, "Tradicional");
                    } else if (tipo.equalsIgnoreCase("Carnitas")) {
                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        String parte = datos[5].trim();
                        taco = new Carnitas(id, tipoTortilla, precio, tieneCebolla, true, parte);
                    } else if (tipo.equalsIgnoreCase("Campechano")) {
                        boolean tieneCebolla = Boolean.parseBoolean(datos[4].trim());
                        String combinacion = datos[5].trim();
                        taco = new Campechano(id, tipoTortilla, precio, tieneCebolla, true, combinacion);
                    } else {
                        throw new TacoNoEncontradoException("El tipo de taco " + tipo + " no se ecnuentra en el menú");
                    }
                    // Si pasa todas las validaciones se agrega
                    listaTacos.add(taco);
                } catch (DatosTacoInvalidosException | TacoNoEncontradoException | OrdenInvalidaException e) {
                    System.out.println("Error en el registro " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Error de formato en números " + e.getMessage());
                }
            }

            lector.close();
            System.out.println("\n¡Archivo leido correctamente!\n");
        } catch (IOException e) {
            System.out.println("Error al abrir o leer el archivo de 'ordenes.txt' ");
        }

        if (!listaTacos.isEmpty()) {
            ArrayList<Taco> ordenInicial = new ArrayList<>(listaTacos);
            matrizDeOrdenes.add(ordenInicial);
        }

        // Mostrar Descripción de
        System.out.println("====Regristro de Taco en la orden====");
        for (Taco t : listaTacos) {
            t.mostrarDescripcion();
        }
    }

    // Método para eliminar un taco dentro de la matriz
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

    // Método para buscar un taco por su Id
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

    // Método para buscar un taco por su Nombre o tipo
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

    // Método para mostrar todas las ordenes con el detalle de cada taco de la orden
    public static void mostrarOrdenes(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        double totalGeneral = 0;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            System.out.println("--------------------------------------------------");
            System.out.println("Orden: " + (i + 1));
            System.out.println("Numero de tacos en la orden: " + matrizDeOrdenes.get(i).size());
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
            System.out.println("El total de la orden " + (i + 1) + "es: $" + totalOrden);
        }
        System.out.println("-------------------------------");
        System.out.println("el total general es: $" + totalGeneral);
    }

    // Métodoo para actualzar los ids de los tacos
    public static void actualizarId(ArrayList<ArrayList<Taco>> matrizDeOrdenes) {
        int nuevoId = 1;
        for (int i = 0; i < matrizDeOrdenes.size(); i++) {
            for (int j = 0; j < matrizDeOrdenes.get(i).size(); j++) {
                matrizDeOrdenes.get(i).get(j).setId(nuevoId);
                nuevoId++;
            }
        }
    }

    // Método para agregar un taco a la orden
    public static void agregarTaco(ArrayList<ArrayList<Taco>> matrizDeOrdenes, int numeroOrden, Taco nuevoTaco) {
        if (numeroOrden > 0 && numeroOrden <= matrizDeOrdenes.size()) {
            matrizDeOrdenes.get(numeroOrden - 1).add(nuevoTaco);
            System.out.println("Se ha agregado un nuevo taco a la orden, en la orden: " + numeroOrden);
            return;
        } else {
            System.out.println("No se ha podido agregar un taco a la orden: " + numeroOrden);
        }
    }
}