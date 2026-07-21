package IntroduccionAPOO.taco1RománEmilianoAmbrizMuro;

// Agregamos el "implements Servible" para que la estructura cumpla formalmente con la interfaz
public abstract class Taco implements Servible {

    private int id;
    private String tipoTortilla;
    private boolean tieneCebolla, tieneSalsa;
    private double precio;
    private String tipoRelleno;

    // Constructor Corregido: Asigna los datos antes de validarlos
    public Taco(int id, String tipoTortilla, double precio, boolean tieneCebolla, boolean tieneSalsa,
            String tipoRelleno) throws DatosTacoInvalidosException {

        this.id = id;
        this.tipoTortilla = tipoTortilla;
        this.precio = precio;
        this.tieneCebolla = tieneCebolla;
        this.tieneSalsa = tieneSalsa;
        this.tipoRelleno = tipoRelleno;

        // Ahora que los atributos ya están asignados, la validación funcionará correctamente
        validarDatos(id, precio);
    }

    // Método para validar los Datos, usando la excepción de DatosTacoInvalidosException
    public void validarDatos(int id, double precio) throws DatosTacoInvalidosException {
        if (id <= 0) {
            throw new DatosTacoInvalidosException("El id de " + id + " debe de ser mayor a cero");
        }
        if (precio <= 0 || precio > 500) { // Validación de datos coherentes para un taco
            throw new DatosTacoInvalidosException(
                    "El precio de $ " + precio + " no es válido (debe ser entre $1 y $500)");
        }
        if (this.tipoTortilla == null
                || (!this.tipoTortilla.equalsIgnoreCase("Maíz") && !this.tipoTortilla.equalsIgnoreCase("Harina"))) {
            throw new DatosTacoInvalidosException("El tipo de tortilla debe ser 'Maíz' o 'Harina'");
        }
    }

    // "Métodos" para obetener la información de un dato privado (Solo obtener la información, mas no modificarla)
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

    // "Métodos" para modificar algun dato que es de tipo private 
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

    // Implemento los métodos de la Interfaz 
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