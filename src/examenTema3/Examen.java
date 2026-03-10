package examenTema3;

import java.util.Arrays;
import java.util.Scanner;

public class Examen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Abrimos el scanner
		Scanner sc = new Scanner(System.in);
		
		//Creamos las constantes filas y columnas
		final int FILAS = 6;
		final int COLUMNAS = 10;
		
		
		//Creamos una matriz para el teatro, con 6 filas y 10 columnas. Todas inicializadas en L(libre)
		char[][] sala = new char[FILAS][COLUMNAS];
        inicializarSala(sala);
		
		//Llamamos a la funcion para que aparezca el menu y podamoa interactuar
        ejecutarAplicacion(sc, sala);
        
        //Cerramos el scanner
        sc.close();
	}
	
	/**
     * Funcion para mostrar el menu
     *
     */
	public static void mostrarMenu() {
        System.out.println("Teatro");
        System.out.println("1. Mostrar sala");
        System.out.println("2. Reservar asiento suelto");
        System.out.println("3. Reservar grupo en una fila");
        System.out.println("4. Confirmar reservas (R -> = O)");
        System.out.println("5. Cancelar reservas (R -> = L)");
        System.out.println("6. Estadisticas");
        System.out.println("7. Salir");
    }
	
	/**
     * Hace que funcione el menu.
     *
     * @param sc   para leer datos por teclado
     * @param sala array con la sala almacenada
     */
	
	public static void ejecutarOpcion(int opcion, Scanner sc, char[][] sala) {
        switch (opcion) {
            case 1:
                imprimirSala(sala);
                break;
            case 2:
                reservarAsiento(sala, sc);
                break;
            case 3:
                //reservarGrupo(scanner, sala);
                break;
            case 4:
                //confirmarReserva(scanner, sala);
                break;
            case 5:
                //cancelarReserva(scanner, sala);
                break;
            case 6:
                //estadisticas(scanner, sala);
                break;
            case 7:
                System.out.println("_-Cerrando programa-_");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
	
	/**
     * Funcion que abre el menu y hace que solo funcione si le das un valor valido.
     *
     * @param sc   para leer datos por teclado
     * @param sala array con la sala almacenada
     */
	public static void ejecutarAplicacion(Scanner sc, char[][] sala) {
        int opcionSeleccionada;

        do {
            mostrarMenu();
            opcionSeleccionada = leerEntero(sc);
            ejecutarOpcion(opcionSeleccionada, sc, sala);
            System.out.println();
        } while (opcionSeleccionada > 7);
    }
	
	/**
     * Lee el numero por consola.
     *
     * @param sc   para leer datos por teclado
     */
	public static int leerEntero(Scanner sc) {

        while (!sc.hasNextInt()) {
            System.out.print("Error. Introduce un número entero: ");
            sc.nextLine();
        }

        int numeroLeido = sc.nextInt();
        sc.nextLine();
        return numeroLeido;
    }
	
	/**
     * Inicializa toda la sala en L(libre).
     *
     * @param sala array con la sala almacenada
     */
	private static void inicializarSala(char[][] sala) {
        for (int i = 0; i < sala.length; i++) {
            for (int j = 0; j < sala[i].length; j++) {
                sala[i][j] = 'L'; 
            }
        }
    }
	
	/**
     * Imprime la sala.
     *
     * @param sala array con la sala almacenada
     */
	public static void imprimirSala(char[][] sala) {
		
		//Creamos un contador que usaremos para imprimir el numero de cada fila
		int contadorFilas = 1;
		
		//Bucle con el que imprimiremos toda la sala
        for (int fila = 0; fila < sala.length; fila++) {
        	System.out.print("Fila " + contadorFilas + "   ");
        	contadorFilas++;
            for (int columna = 0; columna < sala[fila].length; columna++) {
                System.out.print(sala[fila][columna] + "\t");
            }
            System.out.println();
        }
	}
	
	/**
     * Funcion para ver si las posiciones de la sala son validas.
     *
     * @param sala array con la sala almacenada
     */
	public static boolean esPosicionValida(char[][] sala) {
		return Arrays.toString(sala) != null;
	}
	
	/**
     * Funcion para reservar asientos libres.
     *
     * @param sala array con la sala almacenada
     * @param sc lee valores insertados en la consola
     */
	public static boolean reservarAsiento(char[][] sala, Scanner sc) {
		//Creamos las variables asiento y columna
		int asiento;
		int fila;
		
		if(esPosicionValida(sala)) {
			//Pedimos por consola que nos diga donde quiere sentarse
			System.out.println("Que fila quieres");
			fila = sc.nextInt();
			System.out.println("Que asiento quieres");
			asiento = sc.nextInt();
			
			//Si esta L(libre) entra en el condicional
			if(sala[fila][asiento] == 'L') {
			//Cambiamos donde quiere sentarse de L(libre) a R(reservado)
			sala[fila][asiento] = 'R';
			System.out.println("Su asiento ha sido reservado");
			return true;
			}
		}else {
			System.out.println("No ha podido reservarse");
			return false;
		}
		return true;
	}
	
}
