package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

public class Campechano extends Taco implements Servible {

    private String combinacion;

    public Campechano(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa,
            String combinacion) throws DatosTacoInvalidosException {
        super(id, tipoTortilla, precio, tieneCebolla, tieneSalsa, "Campechano");
        if (combinacion == null || combinacion.trim().isEmpty()) {
            throw new DatosTacoInvalidosException("El tipo de combinación para el taco campechano es obligatorio");
        }
        this.combinacion = combinacion;
    }

    public void cambiarCombinacion(String combinacion) {
        this.combinacion = combinacion;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Tipo de relleno: Campechano");
        super.mostrarDescripcion();
        System.out.println("Combinación del campechano: " + combinacion);
        System.out.println();

    }

    @Override
    public void prepararTaco() {
        System.out.println("Se ha preparado el taco campechano");
    }

    // Utilizo la interface
    @Override
    public void servir() {
        System.out.println("Se ha servido el taco Campechano");
    }

    @Override
    public void empacar() {
        System.out.println("Se ha empacado el taco Campechano");
    }

    @Override
    public void cobrarTaco() {
        System.out.println("Se ha cobrado el taco");
    }
}
