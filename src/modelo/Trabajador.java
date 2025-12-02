package modelo;

public class Trabajador extends Persona {

    private String usuario;
    private String contrasena;
    private String cargo; // monitor o recepcionista

    public Trabajador(String dni, String nombre, String usuario, String contrasena, String cargo) {
        super(dni, nombre);
        this.usuario = usuario;
        this.contrasena = contrasena;

        if (cargo.equals("monitor") || cargo.equals("recepcionista")) {
            this.cargo = cargo;
        } else {
            this.cargo = "monitor"; // por defecto
        }
    }

    @Override
    public void visualizar() {
        System.out.println("TRABAJADOR → DNI: " + dni
                + ", Nombre: " + nombre
                + ", Usuario: " + usuario
                + ", Cargo: " + cargo);
    }
}

