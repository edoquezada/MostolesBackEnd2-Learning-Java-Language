package com.example;

public class Persona extends Object {
	/* Propiedades, variables miembros de la clase, campos de lam clase y
	 * atributos de la clase, es todo lo mismo
	 */
	String nombre;
	String primerApellido;
	String segundoApellido;
	Double estatura;
		
	/*	CONSTRUCTORES
	 *	Son metodfos que tiene el mismo nombre de la clase y que se 
	 *	diferencian unos de otros por los parametros que recibe
	 *
	 *	IMPORTANTE: Cuando se crea una clase automaticamente, se le asigna un constructor sin parametros
	 *	que se perderia si creas otro constructor
	 */
	
	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Persona(String nombre, Double estatura) {
		//Antes de java 25 no se podia tener ninguna sentecuia antes de super()
		if (nombre.isEmpty()) {
			IO.println("El nombre no puede estar vacio");
		}
		super();
		this.nombre = nombre;
		this.estatura = estatura;
	}
}
