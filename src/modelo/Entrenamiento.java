package modelo;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

class Entrenamiento {
	private LocalDate fecha;
	private String ejercicio;
	private int repeticiones;

	public Entrenamiento(LocalDate fecha, String ejercicio, int repeticiones) {
		this.fecha = fecha;
		this.ejercicio = ejercicio;
		this.repeticiones = repeticiones;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	@Override
	public String toString() {
		return fecha + " | Ejercicio: " + ejercicio + " | Reps: " + repeticiones;
	}
}
