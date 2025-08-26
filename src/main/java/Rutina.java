
import java.util.ArrayList;

public class Rutina {
    private int rutinaID;
    private String nombre;
    private ArrayList<Ejercicio> listaEjercicios;

    public Rutina(int rutinaID, String nombre) {
        this.rutinaID = rutinaID;
        this.nombre = nombre;
        this.listaEjercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio e) {
        listaEjercicios.add(e);
    }

    public void mostrarRutina() {
        System.out.println("Rutina: " + nombre);
        for (Ejercicio e : listaEjercicios) {
            e.mostrarEjercicio();
        }
    }
}