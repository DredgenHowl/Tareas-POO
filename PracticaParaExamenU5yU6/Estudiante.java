package PracticaParaExamenU5yU6;

public class Estudiante {

    private String numeroControl;
    private String nombre;
    private double promedio;

    public Estudiante(String numeroControl, String nombre, double promedio) throws PromedioInvalidoException{
        this.numeroControl=numeroControl;
        this.nombre=nombre;
        this.promedio=promedio;

        if(promedio < 0.0){
            throw new PromedioInvalidoException("El promedio " + promedio + "no puede ser menor a 0");
        }
        if(promedio >10){
            throw new PromedioInvalidoException("El promedio " + promedio+ " no puede ser mayor a 10");
        }
    }

    public String getNumeroControl(){
        return numeroControl;
    }

    public String getNombre(){
        return nombre;
    }

    public double getPromediop(){
        return promedio;
    }

    //Método para mostrar los datos
    public void mostrarDatos(){
        System.out.println("No.control: " + numeroControl + "|Nombre: " + nombre + "|Promedio: " + promedio);
    }
}
