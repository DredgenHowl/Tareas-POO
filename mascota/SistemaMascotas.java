package mascota;

import java.util.ArrayList;

public class SistemaMascotas {

    public static void main(String[] args) {
        // Estructura de Habitaciones
        ArrayList<Mascota> habitacion1 = new ArrayList<>();
        ArrayList<Mascota> habitacion2 = new ArrayList<>();
        ArrayList<Mascota> habitacion3 = new ArrayList<>();

        // Llenando Habitaciones (Solo objetos reales Perro y Gato)
        habitacion1.add(new Perro(1, "Max", 5, 12.0, true, "Labrador"));

        habitacion2.add(new Gato(3, "Luna", 2, 3.0, false, true));

        habitacion3.add(new Perro(4, "Rocky", 4, 10.5, true, "Doberman"));

        // Matriz del Hospital
        ArrayList<ArrayList<Mascota>> hospital = new ArrayList<>();
        hospital.add(habitacion1);
        hospital.add(habitacion2);
        hospital.add(habitacion3);

        // --- PRUEBAS DEL SISTEMA ---
        System.out.println("------ HOSPITAl ------");
        imprimirHospital(hospital);

        System.out.println("\n==== PROBANDO POLIMORFISMO: SONIDOS ====");
        hacerSonidosHospital(hospital);

        System.out.println("\n==== TRATAMIENTOS Y REVISIÓN (INTERFAZ) ====");
        if (!habitacion1.isEmpty()) {
            habitacion1.get(0).revisar();
            habitacion1.get(0).administrarMedicamento("Amoxicilina");
            habitacion1.get(0).darAlta();
        }

        System.out.println("\n==== BUSQUEDAS EN MATRIZ ====");
        buscarMascotaEnHospitalPorId(hospital, 3);
        buscarMascotaEnHospitalPorNombre(hospital, "Max");

        System.out.println("\n==== ELIMINANDO PACIENTE Y REESCALANDO IDs ====");
        hospitalEliminarPorId(hospital, 4); // Eliminar a Rocky
        actualizarLosIdsDelHospital(hospital);
        imprimirHospital(hospital);
    }

    // =========================================================================
    // MÉTODOS DEL HOSPITAL (OPERACIONES BIDIMENSIONALES FUSIONADAS)
    // =========================================================================

    public static void imprimirHospital(ArrayList<ArrayList<Mascota>> hospital) {
        for (int i = 0; i < hospital.size(); i++) {
            System.out.println("-----------------------------------------------");
            System.out.println("Habitación " + (i + 1));
            System.out.println("No. de mascotas: " + hospital.get(i).size());
            System.out.println("-----------------------------------------------");
            for (int j = 0; j < hospital.get(i).size(); j++) {
                System.out.println("Paciente no. " + (j + 1));
                hospital.get(i).get(j).mostrarDatos();
            }
        }
    }

    public static void hacerSonidosHospital(ArrayList<ArrayList<Mascota>> hospital) {
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                hospital.get(i).get(j).hacerSonido();
            }
        }
    }

    public static void buscarMascotaEnHospitalPorId(ArrayList<ArrayList<Mascota>> hospital, int idBuscar) {
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                if (hospital.get(i).get(j).getId() == idBuscar) {
                    System.out.println("Mascota encontrada en habitación " + (i + 1));
                    hospital.get(i).get(j).mostrarDatos();
                    return;
                }
            }
        }
        System.out.println("Mascota no encontrada con el ID: " + idBuscar);
    }

    public static void buscarMascotaEnHospitalPorNombre(ArrayList<ArrayList<Mascota>> hospital, String nombreBuscar) {
        boolean encontrada = false;
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                if (hospital.get(i).get(j).getNombre().equalsIgnoreCase(nombreBuscar)) {
                    System.out.println("Mascota encontrada en la habitación " + (i + 1));
                    hospital.get(i).get(j).mostrarDatos();
                    encontrada = true;
                }
            }
        }
        if (!encontrada) {
            System.out.println("No existe mascota registrada con el nombre: " + nombreBuscar);
        }
    }

    public static void hospitalEliminarPorId(ArrayList<ArrayList<Mascota>> hospital, int idEliminar) {
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                if (hospital.get(i).get(j).getId() == idEliminar) {
                    hospital.get(i).remove(j);
                    System.out.println("Mascota eliminada correctamente");
                    return;
                }
            }
        }
        System.out.println("Mascota no encontrada con el ID " + idEliminar);
    }

    public static void actualizarLosIdsDelHospital(ArrayList<ArrayList<Mascota>> hospital) {
        int nuevoId = 1;
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                hospital.get(i).get(j).setId(nuevoId);
                nuevoId++;
            }
        }
    }
}