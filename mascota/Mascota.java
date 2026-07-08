package mascota;

public abstract class Mascota implements Atendible {
    // --- ATRIBUTOS (Clase Padre) ---
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private boolean vacunado;

    // Constructor completo
    public Mascota(int id, String nombre, int edad, double peso, boolean vacunado) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.vacunado = vacunado;
    }

    // Sobrecarga 1
    public Mascota(String nombre) {
        this.id = 0;
        this.nombre = nombre;
        this.edad = 0;
        this.peso = 0;
        this.vacunado = false;
    }

    // --- GETTERS Y SETTERS ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean isVacunado() {
        return vacunado;
    }

    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }

    // --- MÉTODOS PROPIOS ---
    public void vacunar() {
        this.vacunado = true;
    }

    public void mostrarDatos() {
        System.out.println("----------------------------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Vacunado: " + (vacunado ? "Si" : "No"));
    }

    public void mostrarDatos(boolean mostrarPeso) {
        System.out.println("Id: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        if (mostrarPeso) {
            System.out.println("Peso: " + peso + " kg");
        }
        System.out.println("Vacunado: " + (vacunado ? "Si" : "No"));
        System.out.println("______________________________");
    }

    public int calcularEdadHumana() {
        return edad * 7;
    }

    // Método abstracto obligatorio para las clases hijas
    public abstract void hacerSonido();
}