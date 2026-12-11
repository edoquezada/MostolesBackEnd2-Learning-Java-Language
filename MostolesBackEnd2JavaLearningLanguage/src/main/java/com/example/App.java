import com.example2.Coche;
import com.example2.Modelo;

void main() {
	/*	
	 * Creacion o instaciación de nuestro primer objeto de tipo persona 
	 * 
	 * se usa un operadfor llamado new como prefijo de un coanstructor
	 * (metodo que tiene el miusmo nombre de la clase)
	 * 
	 */
	
	Persona miPersona = new Persona();
	
	miPersona.nombre = "Belén";
	miPersona.primerApellido = "Peñas";
	
	IO.println("Nombre de miPersona: " + miPersona.nombre);
	
	Persona miPersona2 = new Persona("Vivian", 1.65);
	Persona miPersona3 = new Persona("Vivian", 1.65);
	
	if (miPersona2 == miPersona3) {
		IO.println("Las referencias apuntan a la misma zona de memoria");
	}
	else {
		IO.println("Las referencias apuntan a zonas distintas de ls memoria");
	}
	
	/*Quiero imprimir en la consola las propiedades del objeto que se le ha 
	 * asignado a la variable de referencia miPersona3*/
	IO.println();
	IO.println("Imprimiendo miPersona3");
	IO.println(miPersona3.toString());
	
	/*Comparar miPersona2 miPersona3, es decir, el contenido para ver si son iguales*/
	IO.println();
	if (miPersona2.equals(miPersona3)) {
		IO.println("El mismo contenido");		
	}else {
		IO.println("Contenido diferente");
	}
	
	//Modificadores de acceso
	//1.public
	//2.protected
	//3.package private (por defecto)
	
	Coche coche1 = new Coche();
	
	//Asignarle un nombre al propietario del coche
	
	/*
	 * EL modificador de acceso private implica que el elemento (variable metodo o metodo de la clase)
	 * solamente puede ser accedido dentro de la propia clase, fuera de la clase NI tan siquiera 
	 * por una instancia de la misma clase
	 */
	
	//coche1.propietario;

	/*
	 * IMPORTANTE
	 * Un calse bien diseñada es aquella que tiene todas sus propiedades privadas con modificador de acceso (private)
	 * y que solamente se relaciona con el mundo exterior a traves de metodos públicos denomiados getter and setter
	 * que acceden a dichas propiedades privadas. 
	 */
	
	coche1.setMarca("Renault");
	
	/*
	 * Para establecer el propietario del coche:
	 * 
	 * Variante 1.
	 * Instanciando un objeto persona previamente y pasandolo como parametro al metodo publico setPropietario
	 * 
	 * Variante 2.
	 * Pasando directemente el objeto Persona al metodo setPropietario, sin instanciar o crear el objeto previamente.
	 * 
	 */
	
	// Variante 1	
	Persona propietarioCoche1 = new Persona();
	// intentamos agregar un nombre al propietario del coche1
	propietarioCoche1.nombre = "Eliso";
	coche1.setPropietario(propietarioCoche1);
	
	//Definir el modelo de coche1
	coche1.setModelo(Modelo.ALPINE);
	
	IO.println();
	IO.println("Variante 1.");	
	IO.println("Datos del coche:");
	IO.println(coche1);
	
	// Variante 2
	Coche coche2 = new Coche();
	coche2.setPropietario(new Persona("Julian", 1.70));
	
	/*
	 * Cuando se va a declara una variable, si el compilador puere inferir el dato de dicha variable, 
	 * es preferible a especificar explicitamente el tipo de dato, y aqui les presentamos la palabra reservada "var"
	 * que no es de java 8, si no de versiones posteriores
	 * 
	 */
	
	// Coche coche3 = new Coche();
	var coche3 = new Coche();
	
}

















