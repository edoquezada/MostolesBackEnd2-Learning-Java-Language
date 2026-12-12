package com.example;
/*
 *  Estudio del modificador static
 * 
 *  Los elementos (variable y metodos) solammente pueden existir en el plano de las clases y en el plano de las instancias
 *  
 *  Un elemento que vive, existe, en el plano del as clases es porque no necesita una instancia para poder acceder al mismo
 *  y tiene el modificador static, por otra parte un elemento que se dice que vive, existe en el plano de las instancias
 *  es porque necesita de una instancia para poder existir
 */
public class AmbitoDeLosElementos {	
	
	static int contador = 3;
	int contador2 = 24;
	
	public static void main(String[] args) {
		
		IO.println(contador);
		
		//var obj = new AmbitoDeLosElementos();
		System.out.println(new AmbitoDeLosElementos().contador2);
		
		var empleado1 = new Empleado();
		
		/*
		 * A los elementos static se accede prefijandolos con el nombre de la clase 
		 */
		
		System.out.println("La nacionalidad del empleado es: " + Empleado.NACIONALIDAD); 
		
		/*
		 * Viendo lo anterior nos damos cuenta que el tipo enum es eminentemente static
		 * 
		 */
	}
}
