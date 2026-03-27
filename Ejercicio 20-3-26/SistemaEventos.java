import java.util.*;
import java.util.stream.Collectors;

public class SistemaEventos {
    public static void main(String[] args) {
        List<Evento> eventos = new ArrayList<>();

        Evento ev1 = new Evento("Cosquin Rock", "2026-02-05", "Música");
        ev1.registrarParticipante("11111111");
        ev1.registrarParticipante("22222222");

        Evento ev2 = new Evento("Lollapalooza", "2026-03-20", "Música");
        ev2.registrarParticipante("22222222"); 
        ev2.registrarParticipante("33333333");

        Evento ev3 = new Evento("Hackathon UTN", "2026-05-10", "Tecnología");
        ev3.registrarParticipante("44444444");

        eventos.add(ev1); eventos.add(ev2); eventos.add(ev3);

        long totalUnicos = eventos.stream()
                .flatMap(e -> e.getParticipantesDni().stream())
                .distinct().count();
        System.out.println("Total de participantes únicos: " + totalUnicos);

        Map<String, Long> eventosPorCategoria = eventos.stream()
                .collect(Collectors.groupingBy(Evento::getCategoria, Collectors.counting()));
        System.out.println("Cantidad de eventos por categoría: " + eventosPorCategoria);

        Evento eventoMasPopular = eventos.stream()
                .max(Comparator.comparingInt(Evento::getCantidadParticipantes))
                .orElse(null);
        System.out.println("Evento más popular: " + eventoMasPopular.getNombre());
    }
}