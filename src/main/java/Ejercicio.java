
public class Ejercicio {
    private int ejercicioID;
    private String nombre;
    private String grupoMuscular;
    private String descripcion;

    public Ejercicio(int id, String nombre, String grupoMuscular, String descripcion) {
        this.ejercicioID = id;
        this.nombre = nombre;
        this.grupoMuscular = grupoMuscular;
        this.descripcion = descripcion;
    }

    public void mostrarEjercicio() {
        System.out.println(nombre + " | Grupo: " + grupoMuscular + " | " + descripcion);
    }

    public String getNombre() {
        return nombre;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }
}