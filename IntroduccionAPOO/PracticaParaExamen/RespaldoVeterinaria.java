package IntroduccionAPOO.PracticaParaExamen;

public class RespaldoVeterinaria {

    public static void main(String[]args){

        //Creación de Arreglo de mascota
        RespaldoMascota [] arregloMascota = new RespaldoMascota[4];

        //Declaro las posiciones del arreglo que van a ser objetos Masctoa que contengan los atributos que están dentro del cosntructor
        arregloMascota[0]= new RespaldoMascota(10, "Rocky", "Perro", 4, false);
        arregloMascota[1]= new RespaldoMascota(20, "Zeus", "Perro", 5, true);
        arregloMascota[2]= new RespaldoMascota(30, "Cheto", "Conejo", 10, true );
        arregloMascota[3]= new RespaldoMascota(0, "", "", 0, false);

        arregloMascota[3].setId(40);
        arregloMascota[3].setNombre("Balto");
        arregloMascota[3].setEspecie("Perro");
        arregloMascota[3].setEdad(4);
        arregloMascota[3].setVacuna(true);

        //Usando el setter le cambio la edad a la mascota de la posición [0] del arreglo
        System.out.println("Rocky cumple años");
        arregloMascota[0].setEdad(5);
        for(int i=0; i<arregloMascota.length; i++){
            arregloMascota[i].mostrarDatos();
        }
        
        System.out.println("Buscar e imprimir las mascotas que si están vacunadas: ");
        mostrarMascotVacunada(arregloMascota);

        System.out.println("Buscar la mascota por su ID: ");
        String resultado = imprimirMascotaPorId(arregloMascota, 10);
        System.out.println(resultado);

        System.out.println("Promedio de las edades de las Mascotas: ");
        double promedioEdadresultado = calcularEdadPromedio(arregloMascota);
        System.out.println(promedioEdadresultado);

        System.out.println("Cantidatos a vacunarse: ");
        mostrarCandidatosVacuna(arregloMascota);

        System.out.println("Contador de especies según su tipo: ");
        int resultadoContadorEspecies = contarMascotasPorEspecie(arregloMascota, "Perro");
        System.out.println(resultadoContadorEspecies);

        System.out.println("Verificar cual es la mascota con mas edad de la veterinaria: ");
        mascotaMasVieja(arregloMascota);

        System.out.println("Vacunar a todas las mascotas: ");
        vacunarTodoElEstablecimiento(arregloMascota);
        System.out.println("mostrar a las mascotas vacunadas(se supone que deben de ser todas)");
        mostrarMascotVacunada(arregloMascota);

        System.out.print("Existe la mascota por el nombre?: ");
        System.out.println(existeMascotaPorNombre(arregloMascota, "Zeus"));
        System.out.print("Existe esta otra mascota por nombre?: " );
        System.out.println(existeMascotaPorNombre(arregloMascota, "firulais"));

        System.out.println("las mascotas no vacunadas: ");
        RespaldoMascota[] listaDeNoVacunadas = mascotasNoVacunadas(arregloMascota);
        for(int i=0; i<listaDeNoVacunadas.length; i++){
            listaDeNoVacunadas[i].mostrarDatos();
        }

    }
    
    //Método para mostrar las Mascotas que solo están vacunadas
    public static void mostrarMascotVacunada(RespaldoMascota [] arregloMascota){//como parametro para este metodo solo debo de llamar a la clase Mascota y a al arreglo de mascotas y quedá: "Mascota[]arregloMascota", para su proceso de recorrido al llamar al for
        for(int i=0; i<arregloMascota.length; i++){//utilizo un for para recorrer el arreglo, utilizando el propio arregloMascota con su .length para que recorra la longitud del propio arreglo
            if(arregloMascota[i].isVacunada()){//Acá en el condicional if, dentro de su parentecis para poner la condición, solo debo de poner el nombre del arreglo con su posición [i] y mando a llamar a su "get" que es isVacunada, y ya con eso cumplo el condicional, eso para verifica que dentro de ese arreglo en esa posición i, se cumple esa condición de estar vacunado con ese metodo isVacunado
                arregloMascota[i].mostrarDatos();//pongo el nombre del arreglo en su posicion [i] y mando a llamar al metodo de mostrarDatos
            }
        }
    }

    //Método para buscar Mascotas mediante su id
    public static String imprimirMascotaPorId(RespaldoMascota[]arregloMascota, int idBuscado){//Como parametros de este método utilizo el arreglo "Mascota [] arregloMascota" y dentro de este arreglo instancio/creo una nueva variable de tipo entero para buscar el Id que va a ser "int idBuscado". Pongo que este método sea de tipo String porque si tipo de retorno va a ser de tipo String o null 
        for(int i=0; i<arregloMascota.length; i++){//Utilizo un for para el recorrido del arreglo, y para su recorrido utilizo el propio arreglo con el ".length" para que así solo recorra la longitud exacta del arreglo 
            if(arregloMascota[i].getId() == idBuscado){//utilizo un condicional if y dentro del parentesis de ese condicional utilizo/pongo como como condición que el arreglo en su posición i llamando al getId lo comparo con la varibale que cree como parametro dentro de este metodo, para ver si es que el idBuscado es el mismo que el id dentro del arreglo en esa posición 
                System.out.println("La mascota encontrada por id es: ");
                return arregloMascota[i].getNombre();//El return (lo que va a regresar o el retorno) va a ser el arreglo en su posición i junto con el método "getNombre()", para que así regrese el nombre. Cosa muy importante el metodo(el get) su tipo de dato debe de ser igual al del metodo que se está creando para que justo tenga es emismo tipo de retorno, de otra forma no va a dejar y va a marcar error.
            }
        }
        return null;
    }

    //Método para calcular el promedio de edad
    public static double calcularEdadPromedio(RespaldoMascota[]arregloMascota){
        double acumuladorDeEdad=0;
        for(int i=0; i<arregloMascota.length; i++){
            acumuladorDeEdad+=arregloMascota[i].getEdad();
        }
        double resultadoEdadPromedio = acumuladorDeEdad/arregloMascota.length;
        return resultadoEdadPromedio;
    }

    //Creo un método para candidatos a vacunarse
    public static void mostrarCandidatosVacuna(RespaldoMascota[]arregloMascota){
        for(int i=0; i<arregloMascota.length; i++){
            if(arregloMascota[i].getEspecie().equals("Perro") && arregloMascota[i].getEdad()>=5){
                System.out.println(arregloMascota[i].getNombre() + " es candidato a vacinación");
            }
        }
    }

    //Método para contar mascotas según su especie
    public static int contarMascotasPorEspecie(RespaldoMascota[]arregloMascota, String especieBuscada){
        int contadorTipoEspecie=0;
        for(int i=0; i<arregloMascota.length; i++){
            if(arregloMascota[i].getEspecie().equalsIgnoreCase(especieBuscada)){
                contadorTipoEspecie+=1;
            }
        }
        return contadorTipoEspecie;
    }

    //Creo un método para ver cual es la mascota con mayor edad
    public static void mascotaMasVieja(RespaldoMascota[]arregloMascota){
        RespaldoMascota mayor = arregloMascota[0];
        for(int i=0; i<arregloMascota.length; i++){
            if(arregloMascota[i].getEdad() > mayor.getEdad()){
                mayor=arregloMascota[i];
            }
        }
        System.out.println("La mascota mas vieja es: " + mayor);
    }

    //Creo un método para vacunar a todo el establecimiento
    public static void vacunarTodoElEstablecimiento(RespaldoMascota[]arregloMascota){
        for(int i=0; i<arregloMascota.length; i++){
            if(arregloMascota[i].isVacunada() == false ){
                arregloMascota[i].setVacuna(true);
                System.out.println("Se ha vacunado a: " + arregloMascota[i].getNombre());
            }
        }
    }

    //Creo un método para ver si la mascota se encuentra dentro solo por el nombre
    public static boolean existeMascotaPorNombre(RespaldoMascota[]arregloMascotas, String nombreBuscado){
        boolean encontrada = false;
        for(int i=0; i<arregloMascotas.length; i++){
            if(arregloMascotas[i].getNombre().equalsIgnoreCase(nombreBuscado)){
                encontrada = true;
                break;
            }
        }
        System.out.println(nombreBuscado);
        return encontrada;
    }

    //Creo un método para obtener a las masctoas que no están vacunadas
    public static RespaldoMascota[] mascotasNoVacunadas(RespaldoMascota[]arregloMascota){
        int contadorMascotasNoVacunadas=arregloMascota.length;
        for(int i=0; i<arregloMascota.length; i++){
            if(arregloMascota[i].isVacunada()){
                contadorMascotasNoVacunadas= contadorMascotasNoVacunadas-1;
            }
        }

        RespaldoMascota[] noVacunadas= new RespaldoMascota[contadorMascotasNoVacunadas];

        int j=0;

        for(int i=0; i<arregloMascota.length; i++){
            if(!arregloMascota[i].isVacunada()){
                noVacunadas[j]=arregloMascota[i];
                j++;
            }
        }
        return noVacunadas;
    }
}