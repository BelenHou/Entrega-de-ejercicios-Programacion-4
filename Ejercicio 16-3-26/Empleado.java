import java.util.*;
import java.util.stream.Collectors;

public class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private int anosExperiencia;

    public Empleado(String nombre, String departamento, double salario, int anosExperiencia) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.salario = salario;
        this.anosExperiencia = anosExperiencia;
    }

    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }
    public double getSalario() { return salario; }
    public int getAnosExperiencia() { return anosExperiencia; }

    @Override
    public String toString() {
        return nombre + " (" + departamento + ") - $" + salario;
    }

    public static void main(String[] args) {
        List<Empleado> empleados = Arrays.asList(
            new Empleado("Ana", "IT", 3500, 5),
            new Empleado("Luis", "Ventas", 3000, 3),
            new Empleado("Maria", "IT", 4000, 8),
            new Empleado("Pedro", "RRHH", 3200, 4),
            new Empleado("Sofia", "Ventas", 3100, 2)
        );

        System.out.println("--- RESULTADOS DEL ANÁLISIS ---");

        // 1. Filtrar por departamento (ej: "IT")
        List<Empleado> empleadosIT = empleados.stream()
            .filter(e -> e.getDepartamento().equals("IT"))
            .collect(Collectors.toList());
        System.out.println("1. Empleados de IT: " + empleadosIT);

        // 2. Calcular salario promedio
        double salarioPromedio = empleados.stream()
            .mapToDouble(Empleado::getSalario)
            .average()
            .orElse(0.0);
        System.out.println("2. Salario promedio global: $" + salarioPromedio);

        // 3. Encontrar máximo salario
        Empleado maxSalario = empleados.stream()
            .max(Comparator.comparingDouble(Empleado::getSalario))
            .orElse(null);
        System.out.println("3. Empleado con salario máximo: " + maxSalario);

        // 4. Agrupar por departamento
        Map<String, List<Empleado>> agrupadosPorDepto = empleados.stream()
            .collect(Collectors.groupingBy(Empleado::getDepartamento));
        System.out.println("4. Agrupados por departamento: " + agrupadosPorDepto);

        // 5. Filtrar senior (> 3 años de experiencia y salario > 3000)
        List<Empleado> seniors = empleados.stream()
            .filter(e -> e.getAnosExperiencia() > 3 && e.getSalario() > 3000)
            .collect(Collectors.toList());
        System.out.println("5. Empleados Senior: " + seniors);
    }
}