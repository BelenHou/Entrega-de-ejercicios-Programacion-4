package camiones;
import vehiculos.Vehiculo;

public class Camion extends Vehiculo {
    private double capacidadCargaToneladas;
    // Constante que no se puede modificar
    private static final double CONSUMO_BASE_POR_KM = 0.3; 

    public Camion(String marca, String modelo, int anio, double capacidadCargaToneladas) {
        super(marca, modelo, anio);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    public double getCapacidadCargaToneladas() { return capacidadCargaToneladas; }
    public void setCapacidadCargaToneladas(double capacidadCarga) { this.capacidadCargaToneladas = capacidadCarga; }

    @Override
    public double calcularConsumo(double kilometros) {
        return kilometros * (CONSUMO_BASE_POR_KM + (capacidadCargaToneladas * 0.05));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Camión: " + getMarca() + " " + getModelo() + " (" + getAnio() + ") - Carga: " + capacidadCargaToneladas + " ton");
    }
}