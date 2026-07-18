package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

public class Carnitas extends Taco implements Servible {

    private String parte;

    public Carnitas(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa, String parte)
            throws DatosTacoInvalidosException {
        super(id, tipoTortilla, precio, tieneCebolla, tieneSalsa, "Carnitas");
        if (parte == null || parte.trim().isEmpty()) {
            throw new DatosTacoInvalidosException("El tipo de parte para el taco de carnitas es obligatorio");
        }
        this.parte = parte;
    }

    public String getParte() {
        return parte;
    }

    public void cambiarParte(String parte) {
        this.parte = parte;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Tipo de relleno: Carnitas");
        super.mostrarDescripcion();
        System.out.println("Parte de las carnitas: " + parte);
        System.out.println();
    }

    @Override
    public void prepararTaco() {
        System.out.println("Se ha preparado el taco de Carnitas");
    }

    // Utilizo la interface
    @Override
    public void servir() {
        System.out.println("Se ha servido el taco de Carnitas");
    }

    @Override
    public void empacar() {
        System.out.println("Se ha empacado el taco de carnitas");
    }

    @Override
    public void cobrarTaco() {
        System.out.println("Se ha cobrado el taco");
    }

}
