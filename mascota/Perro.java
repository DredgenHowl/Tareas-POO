package mascota;

public class Perro extends Mascota {
    private String raza;

    public Perro(int id, String nombre, int edad, double peso, boolean vacunado, String raza) {
        super(id, nombre, edad, peso, vacunado);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Raza: " + raza);
        System.out.println("Tipo: Perro");
        System.out.println("----------------------------------------------------");
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: Guau guau");
    }

    // Implementación de la interfaz Atendible
    @Override
    public void revisar() {
        System.out.println(getNombre() + " fue revisado por el doctor.");
    }

    @Override
    public void administrarMedicamento(String medicamento) {
        System.out.println(getNombre() + " recibió el medicamento: " + medicamento);
    }

    @Override
    public void darAlta() {
        System.out.println(getNombre() + " fue dado de alta.");
    }
}