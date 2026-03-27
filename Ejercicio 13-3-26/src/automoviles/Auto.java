package automoviles;
import vehiculos.Vehiculo;

// Esta clase no puede tener clases hijas (final)
public final class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int anio, int cantidadPuertas) {
        super(marca, modelo, anio);
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() { return cantidadPuertas; }
    public void setCantidadPuertas(int cantidadPuertas) { this.cantidadPuertas = cantidadPuertas; }

    @Override
    public double calcularConsumo(double kilometros) {
        return kilometros * 0.08; // 8 litros cada 100km
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto: " + getMarca() + " " + getModelo() + " (" + getAnio() + ") - Puertas: " + cantidadPuertas);
    }
}