package mascota;

public class Gato extends Mascota {
    private boolean esCallejero;

    public Gato(int id, String nombre, int edad, double peso, boolean vacunado, boolean esCallejero) {
        super(id, nombre, edad, peso, vacunado);
        this.esCallejero = esCallejero;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Vive en casa: " + (esCallejero ? "No" : "Si"));
        System.out.println("Tipo: Gato");
        System.out.println("----------------------------------------------------");
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: Miau");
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