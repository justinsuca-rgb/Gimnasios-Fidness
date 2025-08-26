
public class UsuarioPremium extends Usuario {
    private boolean accesoVideosHD;

    public UsuarioPremium(int id, String nombre, String correo, String usuario, String contrasena) {
        super(id, nombre, correo, usuario, contrasena);
        this.accesoVideosHD = true;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Premium | Acceso HD: " + accesoVideosHD);
    }
}