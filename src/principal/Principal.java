package principal;

import java.time.LocalDate;
import java.util.HashMap;

import modelo.Cliente;
import modelo.Entrenamiento;

public class Principal {

	public static void main(String[] args) {
		HashMap<String, Entrenamiento> map = new HashMap<String, Entrenamiento>();
		Cliente c = new Cliente("12345678A", "Iker Lopez", LocalDate.now());

		c.agregarEntrenamiento(LocalDate.of(2025, 1, 11), "Sentadillas", 20);
		c.agregarEntrenamiento(LocalDate.of(2025, 1, 12), "Flexiones", 30);
		c.agregarEntrenamiento(LocalDate.of(2025, 1, 13), "Burpees", 15);
		
		System.out.println(c);

	}

}
