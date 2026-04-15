package Actividad6_Lafuente;


public class Main {

	public static void main(String[] args) {
		
		// Crear un objeto Estudiante
        Estudiante estudiante1 = new Estudiante("Piter", "Void", "GustavoVoid@gmail.com", "Avenida Nunca Viva", 1144626, 98226969, 2069, 1, "Filosofo" );
        
        System.err.println("---Estudiante 1---");
        estudiante1.mostrarDatos();
      
        Estudiante estudiante2 = new Estudiante("Goku", "Pepsi", "Gokugoat@gmail.com", "Monte Paoz", 117782372, 4332128, 799, 14, "Ingenieria" );
        
        System.err.println("\n---Estudiante 2---");
        estudiante2.mostrarDatos();
	}

}
