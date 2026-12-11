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
	
}