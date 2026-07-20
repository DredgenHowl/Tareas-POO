package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

// Agregamos el "implements Servible" para que la estructura cumpla formalmente con la interfaz
public abstract class Taco implements Servible {

    private int id;
    private String tipoTortilla;
    private boolean tieneCebolla, tieneSalsa;
    private double precio;
    private String tipoRelleno;

    // Constructor
    public Taco(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa,
            String tipoRelleno) throws DatosTacoInvalidosException {

        validarDatos(id, precio);

        this.id = id;
        this.tipoTortilla = tipoTortilla;
        this.precio = precio;
        this.tieneCebolla = tieneCebolla;
        this.tieneSalsa = tieneSalsa;
        this.tipoRelleno = tipoRelleno;
    }

    // Método privado para validar los Datos, usando la excepción de
    // DatosTacoInvalidosException
    public void validarDatos(int id, double precio) throws DatosTacoInvalidosException {
        if (id <= 0) {
            throw new DatosTacoInvalidosException("El id de " + id + " debe de ser mayor a cero");
        }
        if (precio <= 0) {
            throw new DatosTacoInvalidosException("El precio de $ " + precio + " debe de ser mayor a cero");
        }
    }

    // GET: función de consultar datos (Getters)
    public String getTipoRelleno() {
        return tipoRelleno;
    }

    public int getId() {
        return id;
    }

    public String getTipoTortilla() {
        return tipoTortilla;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isTieneCebolla() {
        return tieneCebolla;
    }

    public boolean isTieneSalsa() {
        return tieneSalsa;
    }

    // Note: Método para establecer/modificar un Id (Setters)
    public void setId(int id) {
        this.id = id;
    }

    public void setTipoTortilla(String tipoTortilla) {
        this.tipoTortilla = tipoTortilla;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setTieneCebolla(boolean tieneCebolla) {
        this.tieneCebolla = tieneCebolla;
    }

    public void setTieneSalsa(boolean tieneSalsa) {
        this.tieneSalsa = tieneSalsa;
    }

    // Métodos: Cambian el estado del objeto
    public void agregarSalsa() {
        this.tieneSalsa = true;
    }

    public void quitarCebolla() {
        this.tieneCebolla = false;
    }

    public void mostrarDescripcion() {
        System.out.println("Tiene tortilla: " + tipoTortilla);
        System.out.println("Cebolla: " + (tieneCebolla ? "Si" : "No"));
        System.out.println("Salsa: " + (tieneSalsa ? "Si" : "No"));
        System.out.println("Precio: $" + precio);
    }

    public abstract void prepararTaco();

    // Implementamos formalmente los métodos de la interfaz Servible con @Override
    @Override
    public void servir() {
        System.out.println("Sirviendo el taco de " + tipoRelleno + " en el plato.");
    }

    @Override
    public void empacar() {
        System.out.println("Empacando el taco de " + tipoRelleno + " para llevar.");
    }

    @Override
    public void cobrarTaco() {
        System.out.println("Cobrando taco... Precio: $" + precio);
    }
}