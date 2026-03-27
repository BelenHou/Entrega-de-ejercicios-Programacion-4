package motos;
import vehiculos.Vehiculo;

public class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() { return cilindrada; }
    public void setCilindrada(int cilindrada) { this.cilindrada = cilindrada; }

    // Este método no podrá ser sobrescrito por ninguna subclase futura de Moto
    @Override
    public final void mostrarInfo() {
        System.out.println("Moto: " + getMarca() + " " + getModelo() + " (" + getAnio() + ") - Cilindrada: " + cilindrada + "cc");
    }

    @Override
    public double calcularConsumo(double kilometros) {
        return kilometros * 0.04; // 4 litros cada 100km
    }
}