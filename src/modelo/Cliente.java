package modelo;

import java.time.LocalDate;
import java.util.HashMap;

public class Cliente extends Persona {
	private LocalDate fechaAlta;
	private HashMap<String, Entrenamiento> entrenamientos;
	private int contador;

	public Cliente(String dni, String nombre, LocalDate fechaAlta) {
		super(dni, nombre);
		this.fechaAlta = fechaAlta;
		this.entrenamientos = new HashMap<>();
		this.contador = 100;
	}

	public void agregarEntrenamiento(LocalDate fecha, String ejercicio, int repeticiones) {
		String codigo = "WOD-" + contador++;// un codigo unnico que cada vez se incrementa 1, se crea nuevo objeto de
											// entrenamiento
		entrenamientos.put(codigo, new Entrenamiento(fecha, ejercicio, repeticiones));
	}

	public void visualizar() {
		System.out.println("CLIENTE → DNI: " + dni + ", Nombre: " + nombre + ", Fecha Alta: " + fechaAlta);
		System.out.println("--- ENTRENAMIENTOS ---");
		// recorre las claves del hashmap
		for (String codigo : entrenamientos.keySet()) {
			System.out.println(codigo + " → " + entrenamientos.get(codigo));
			// Con la clave accedes al objeto Entrenaniento, es decir, al valor
			Entrenamiento entrenamiento = entrenamientos.get(codigo);
			// Mostrar la info de entrenamiento
			System.out.println(entrenamiento.toString());

		}
	}
}
