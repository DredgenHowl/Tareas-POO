package IntroduccionAPOO.PracticaParaExamen;

public class Veterinaria {

    public static void main(String[]args){

        //Creación de Arreglo de mascota
        Mascota [] arregloMascota = new Mascota[3];

        //Declaro las posiciones del arreglo que van a ser objetos Masctoa que contengan los atributos que están dentro del cosntructor
        arregloMascota[0]= new Mascota(10, "Rocky", "Perro", 4, false);
        arregloMascota[1]= new Mascota(20, "Zeus", "Perro", 5, true);
        arregloMascota[2]= new Mascota(30, "Cheto", "Conejo", 10, true );
        
        System.out.println("Buscar e imprimir las mascotas que si están vacunadas: ");
        mostrarMascotVacunada(arregloMascota);

        System.out.println("Buscar la mascota por su ID: ");
        String resultado = imprimirMascotaPorId(arregloMascota, 10);
        System.out.println(resultado);


    }
    
    //Método para mostrar las Mascotas que solo están vacunadas
    public static void mostrarMascotVacunada(Mascota [] arregloMascota){//como parametro para este metodo solo debo de llamar a la clase Mascota y a al arreglo de mascotas y quedá: "Mascota[]arregloMascota", para su proceso de recorrido al llamar al for
        for(int i=0; i<arregloMascota.length; i++){//utilizo un for para recorrer el arreglo, utilizando el propio arregloMascota con su .length para que recorra la longitud del propio arreglo
            if(arregloMascota[i].isVacunada()){//Acá en el condicional if, dentro de su parentecis para poner la condición, solo debo de poner el nombre del arreglo con su posición [i] y mando a llamar a su "get" que es isVacunada, y ya con eso cumplo el condicional, eso para verifica que dentro de ese arreglo en esa posición i, se cumple esa condición de estar vacunado con ese metodo isVacunado
                arregloMascota[i].mostrarDatos();//pongo el nombre del arreglo en su posicion [i] y mando a llamar al metodo de mostrarDatos
            }
        }
    }

    //Método para buscar Mascotas mediante su id
    public static String imprimirMascotaPorId(Mascota[]arregloMascota, int idBuscado){//Como parametros de este método utilizo el arreglo "Mascota [] arregloMascota" y dentro de este arreglo instancio/creo una nueva variable de tipo entero para buscar el Id que va a ser "int idBuscado". Pongo que este método sea de tipo String porque si tipo de retorno va a ser de tipo String o null 
        for(int i=0; i<arregloMascota.length; i++){//Utilizo un for para el recorrido del arreglo, y para su recorrido utilizo el propio arreglo con el ".length" para que así solo recorra la longitud exacta del arreglo 
            if(arregloMascota[i].getId() == idBuscado){//utilizo un condicional if y dentro del parentesis de ese condicional utilizo/pongo como como condición que el arreglo en su posición i llamando al getId lo comparo con la varibale que cree como parametro dentro de este metodo, para ver si es que el idBuscado es el mismo que el id dentro del arreglo en esa posición 
                System.out.println("La mascota encontrada por id es: ");
                return arregloMascota[i].getNombre();//El return (lo que va a regresar o el retorno) va a ser el arreglo en su posición i junto con el método "getNombre()", para que así regrese el nombre. Cosa muy importante el metodo(el get) su tipo de dato debe de ser igual al del metodo que se está creando para que justo tenga es emismo tipo de retorno, de otra forma no va a dejar y va a marcar error.
            }
        }
        return null;
    }

}
