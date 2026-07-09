package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

public class Carnitas extends Taco implements Servible {

    private String parte;

    public Carnitas(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa,
            String parte) {
        super(id, tipoTortilla, precio, tieneCebolla, tieneSalsa);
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
        System.out.println("------------------------------------");
        System.out.println("Tipo de relleno: Carnitas");
        super.mostrarDescripcion();
        System.out.println("Parte de las carnitas: " + parte);
        System.out.println("------------------------------------");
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
    public void agregarComplemento(String complemento) {
        System.out.println("Se ha agregado " + complemento + "cómo complemento al taco de Carnitas");
    }

    @Override
    public void empacar() {
        System.out.println("Se ha empacado el taco de carnitas");
    }

}
