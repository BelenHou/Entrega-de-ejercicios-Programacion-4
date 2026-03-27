import java.util.HashSet;
import java.util.Set;

public class Evento {
    private String nombre;
    private String categoria;
    private Set<String> participantesDni;

    public Evento(String nombre, String fecha, String categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.participantesDni = new HashSet<>(); 
    }

    public void registrarParticipante(String dni) { participantesDni.add(dni); }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public Set<String> getParticipantesDni() { return participantesDni; }
    public int getCantidadParticipantes() { return participantesDni.size(); }
}