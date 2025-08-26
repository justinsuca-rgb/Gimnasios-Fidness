
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try {
            // Usuarios
            Usuario usuario = new Usuario(1, "Juan Pérez", "juan@mail.com", "juan123", "clave123");
            UsuarioPremium premium = new UsuarioPremium(2, "Ana Torres", "ana@mail.com", "ana123", "premium123");

            // Validar login
            if (usuario.iniciarSesion("juan123", "clave123")) {
                System.out.println("✅ Inicio de sesión exitoso.");
            } else {
                System.out.println("❌ Credenciales incorrectas.");
            }

            // Ejercicios
            Ejercicio sentadilla = new Ejercicio(1, "Sentadilla", "Pierna", "Ejercicio para fortalecer piernas.");
            Ejercicio dominadas = new Ejercicio(2, "Dominadas", "Espalda", "Ejercicio para espalda.");

            // Rutina
            Rutina rutina = new Rutina(101, "Rutina de fuerza");
            rutina.agregarEjercicio(sentadilla);
            rutina.agregarEjercicio(dominadas);

            // Mostrar todo
            rutina.mostrarRutina();
            premium.mostrarDatos();

        } catch (Exception e) {
            System.out.println("Error en ejecución: " + e.getMessage());
        }
    }
}