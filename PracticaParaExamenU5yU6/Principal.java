package PracticaParaExamenU5yU6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


public class Principal {

    public static void main(String[]args){

        ArrayList<Estudiante>listaEstudiante = new ArrayList<>();

        try{
            FileReader archivo = new FileReader("estudiantes.txt");
            BufferedReader lector = new BufferedReader(archivo);
            String linea;

            while((linea = lector.readLine()) != null){
                if(linea.trim().isEmpty())continue;

                String [] datos = linea.split(";");

                if(datos.length <= 3){
                    try{
                        String numeroControl = datos[0].trim();
                        String nombre = datos[1].trim();
                        double promedio = Double.parseDouble(datos[0].trim());

                        Estudiante est = new Estudiante(numeroControl, nombre, promedio);
                        listaEstudiante.add(est);
                    }catch(PromedioInvalidoException e ){
                        System.out.println("Error " + e.getMessage());
                    }catch(NumberFormatException e){
                        System.out.println("Error " + e.getMessage());
                    }
                }
            }
            lector.close();
        }catch(IOException e){
            System.out.println("Error al leer 'estudaintes.txt'");
        }

        System.out.println("Mostrar Estudiantes si adminitdos");
        mostarEstudiantesAdmitidos(listaEstudiante);
    }

    public static void mostarEstudiantesAdmitidos(ArrayList<Estudiante>listaEstudiante){
        for(int i=0; i<listaEstudiante.size(); i++){
            listaEstudiante.get(i).mostrarDatos();
        }
    }

}
