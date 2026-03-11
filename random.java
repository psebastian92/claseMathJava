package clasemath;

public class random {
	public static void main(String[] args) {

		// Math.random debe almacenarse en una variable DOUBLE
		double random = Math.random();

		// Solo para ver lo que se genera: mostramos en pantalla el numero random
		// generado
		System.out.println("Numero generado como DOUBLE: " + random);

		/*
		 * Ahora, casteamos el DOUBLE a INT, y lo multiplicamos por 10 (a modo de
		 * ejemplo). (random * 10) va entre paréntesis. Si no, primero se hace 
		 * (int random) y eso da 0 (se castea 0,... y se obtiene el entero, que es 0). 
		 */
		int randomEntero = (int) (random * 10);

		// Visualizamos por pantalla el numero random generado
		System.out.println("Numero generado como ENTERO: " + randomEntero);
	}
}
