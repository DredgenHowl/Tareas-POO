package IntroduccionAPOO.PracticaParaExamen;

public class Mascota {
    
    //Declaracion de atributos
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private boolean vacunada;

    //Constructor
    public Mascota(int id, String nombre, String especie, int edad, boolean vacunada){
        this.id=id;
        this.nombre=nombre;
        this.especie=especie;
        this.edad=edad;
        this.vacunada=vacunada;
    }

    //Getter
    public int getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public String getEspecie(){
        return especie;
    }

    public int getEdad(){
        return edad;
    }

    public boolean isVacunada(){
        return vacunada;
    }

    //Mostrar los datos de la Mascota
    public void mostrarDatos(){
        System.out.println();
        System.out.println("---------------------------------------");
        System.out.println("Los datos de la mascota son: ");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad);
        System.out.println("Está vacunada: " + (vacunada?"si":"no"));
        System.out.println("---------------------------------------");
        System.out.println();
    }
}
