package Actividad6_Lafuente;


public class Estudiante extends Persona {
	
	private int legajo,anio_ingreso, Cant_Mate_aprob;
	private String carrera_curso;
	
		//Constructor de la clase "Estudiante"
	public Estudiante(String nombre, String apellido, String email, String direccion, int telefono, int legajo, int anio_ingreso, int cant_Mate_aprob, String carrera_curso) {
		super(nombre, apellido, email, direccion, telefono);
		this.legajo = legajo;
		this.anio_ingreso = anio_ingreso;
		Cant_Mate_aprob = cant_Mate_aprob;
		this.carrera_curso = carrera_curso;
	}

	public int getLegajo() {
		return legajo;
	}

	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}

	public int getAnio_ingreso() {
		return anio_ingreso;
	}

	public void setAnio_ingreso(int anio_ingreso) {
		this.anio_ingreso = anio_ingreso;
	}

	public int getCant_Mate_aprob() {
		return Cant_Mate_aprob;
	}

	public void setCant_Mate_aprob(int cant_Mate_aprob) {
		Cant_Mate_aprob = cant_Mate_aprob;
	}

	public String getCarrera_curso() {
		return carrera_curso;
	}

	public void setCarrera_curso(String carrera_curso) {
		this.carrera_curso = carrera_curso;
	}
	
	
	
	
	

	

	
	@Override
	public String toString() {
		return "Datos del Estudiante \n Nombre=" + getNombre()
				+ " Apellido=" + getApellido() + " Email=" + getEmail() + " Direccion="
				+ getDireccion() + " Telefono=" + getTelefono()  + " Legajo=" + legajo + " Año de ingreso=" + anio_ingreso + " Materias aprobadas="
				+ Cant_Mate_aprob + " Carrera=" + carrera_curso;
	}

	public void mostrarDatos() {
		System.out.println(toString());
	}

	
}
