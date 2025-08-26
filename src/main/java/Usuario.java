
public class Usuario {
    protected int usuarioID;
    protected String nombre;
    protected String correo;
    protected String usuario;
    protected String contrasena;

    public Usuario(int id, String nombre, String correo, String usuario, String contrasena) {
        this.usuarioID = id;
        this.nombre = nombre;
        this.correo = correo;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public boolean iniciarSesion(String usuario, String contrasena) {
        return this.usuario.equals(usuario) && this.contrasena.equals(contrasena);
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " | Usuario: " + usuario);
    }
}