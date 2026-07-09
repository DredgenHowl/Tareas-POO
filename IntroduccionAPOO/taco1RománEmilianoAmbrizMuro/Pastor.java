package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

public class Pastor extends Taco implements Servible {

    private boolean tienePiña;

    private String tipoAdobo;

    public Pastor(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa,
            boolean tienePiña, String tipoAdobo) {
        super(id, tipoTortilla, precio, tieneCebolla, tieneSalsa);
        this.tienePiña = tienePiña;
        this.tipoAdobo = tipoAdobo;
    }

    public boolean isTienePiña() {
        return tienePiña;
    }

    public void agregarPiña() {
        this.tienePiña = true;
    }

    public String getTipoAdobo() {
        return tipoAdobo;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("----------------------------------");
        System.out.println("Tipo de relleno: Pastor");
        super.mostrarDescripcion();
        System.out.println("Tiene Piña?: " + (tienePiña ? "si" : "no"));
        System.out.println("Tipo de Adobo: " + tipoAdobo);
        System.out.println("----------------------------------");
    }

    @Override
    public void prepararTaco() {
        System.out.println("El taco de pastor ha sido preparado");
    }

    // Utilizo la interface
    @Override
    public void servir() {
        System.out.println("Se ha servido el taco de pastor");
    }

    @Override
    public void agregarComplemento(String complemento) {
        System.out.println("Se ha agregado " + complemento + "cómo complemento al taco de pastor");
    }

    @Override
    public void empacar() {
        System.out.println("Se ha empacado el taco de pastor");
    }
}
