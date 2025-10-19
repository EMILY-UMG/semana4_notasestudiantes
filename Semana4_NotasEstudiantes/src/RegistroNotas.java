import java.util.Scanner;

public class RegistroNotas {

    static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    static boolean aprueba(double promedio) {
        return promedio >= 61;
    }

    static void mostrarResumen(String[] nombres, double[] promedios, boolean[] estados, int cantidad) {
        System.out.println("\nResumen de estudiantes:");
        System.out.println("------------------------");
        for (int i = 0; i < cantidad; i++) {
            String estado = estados[i] ? "Aprobado" : "Reprobado";
            System.out.printf("Nombre: %s\tPromedio: %.2f\tEstado: %s%n", nombres[i], promedios[i], estado);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos estudiantes desea ingresar? (máximo 5): ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        if (cantidad > 5) cantidad = 5;

        String[] nombres = new String[cantidad];
        double[] promedios = new double[cantidad];
        boolean[] estados = new boolean[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nEstudiante #" + (i + 1));
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            System.out.print("Valor nota 1: ");
            double n1 = sc.nextDouble();
            System.out.print("Valor nota 2: ");
            double n2 = sc.nextDouble();
            System.out.print("Valor nota 3: ");
            double n3 = sc.nextDouble();
            sc.nextLine();

            double promedio = calcularPromedio(n1, n2, n3);
            boolean estado = aprueba(promedio);

            promedios[i] = promedio;
            estados[i] = estado;
        }

        mostrarResumen(nombres, promedios, estados, cantidad);
        sc.close();
    }
}
