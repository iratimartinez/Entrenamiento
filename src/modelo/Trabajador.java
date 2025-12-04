package modelo;

public class Trabajador extends Persona {

    private String usuario;
    private String contrasena;
    private Cargo cargo; // monitor o recepcionista

    public Trabajador(String dni, String nombre, String usuario, String contrasena, Cargo cargo) {
        super(dni, nombre);
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.cargo=cargo;     
    }

    @Override
    public void visualizar() {
        System.out.println("TRABAJADOR → DNI: " + dni
                + ", Nombre: " + nombre
                + ", Usuario: " + usuario+ "Contraseña: " + contrasena
                + ", Cargo: " + cargo);
    }
}

