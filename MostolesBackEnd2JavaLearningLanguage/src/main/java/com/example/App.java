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
}