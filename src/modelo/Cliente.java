package modelo;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;


class Cliente extends Persona {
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
		String codigo = "WOD-" + contador++;
		entrenamientos.put(codigo, new Entrenamiento(fecha, ejercicio, repeticiones));
	}

	public void modificarFechasEntrenamientos() {
		Iterator<Map.Entry<String, Entrenamiento>> it = entrenamientos.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Entrenamiento> entry = it.next();
			Entrenamiento e = entry.getValue();
			e.setFecha(e.getFecha().plusDays(1));
		}
	}

	@Override
	public void visualizar() {
		System.out.println("CLIENTE → DNI: " + dni + ", Nombre: " + nombre + ", Fecha Alta: " + fechaAlta);
		System.out.println("--- ENTRENAMIENTOS ---");
		for (String codigo : entrenamientos.keySet()) {
			System.out.println(codigo + " → " + entrenamientos.get(codigo));
		}
	}
}
