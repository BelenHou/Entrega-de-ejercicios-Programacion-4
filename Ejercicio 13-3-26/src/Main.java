import vehiculos.Vehiculo;
import automoviles.Auto;
import camiones.Camion;
import motos.Moto;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new Auto("Toyota", "Corolla", 2023, 5));
        flota.add(new Camion("Volvo", "FH16", 2022, 25.5));
        flota.add(new Moto("Honda", "CBR", 2024, 600));

        System.out.println("--- INFORMACIÓN DE LA FLOTA ---");
        for (Vehiculo v : flota) {
            v.mostrarInfo();
            System.out.println("Consumo estimado en 100km: " + v.calcularConsumo(100) + " litros\n");
        }

        System.out.println("--- ESTADÍSTICAS GLOBALES ---");
        System.out.println("Total de vehículos registrados en el sistema: " + Vehiculo.getTotalVehiculos());
    }
}