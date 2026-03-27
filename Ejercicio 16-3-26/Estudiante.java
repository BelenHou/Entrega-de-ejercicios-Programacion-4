import java.util.List;
import java.util.Objects;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

public class Estudiante {
    private int id;
    private String nombre;
    private String email;
    private List<Integer> calificaciones;

    public Estudiante(int id, String nombre, String email, List<Integer> calificaciones) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.calificaciones = calificaciones;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public List<Integer> getCalificaciones() { return calificaciones; }

    @Override
    public boolean equals(Object obj) {
        // 1. Comparar referencias
        if (this == obj) return true;
        // 2. Verificar nulidad y tipo
        if (obj == null || getClass() != obj.getClass()) return false;
        // 3. Cast y comparar el campo relevante (id)
        Estudiante otro = (Estudiante) obj;
        return this.id == otro.id;
    }

    @Override
    public int hashCode() {
        // Usar Objects.hash para generar el código basado en el id
        return Objects.hash(id);
    }

    public static void main(String[] args) {
        Set<Estudiante> estudiantes = new HashSet<>();
        estudiantes.add(new Estudiante(1, "Ana", "ana@email.com", Arrays.asList(8, 9, 7)));
        // Al intentar agregar otro con el mismo ID, el HashSet usa equals() y lo detecta como duplicado
        estudiantes.add(new Estudiante(1, "Ana", "ana@email.com", Arrays.asList(8, 9, 7)));
        
        System.out.println("Cantidad de estudiantes: " + estudiantes.size()); // Debe imprimir 1
    }
}