import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("=== CALCULADORA DE TIEMPO DE VIAJE ===");

        System.out.println("Seleccione el vehículo:");
        System.out.println("1. Camión");
        System.out.println("2. Avión de Carga");
        System.out.print("Opción: ");
        int opcion = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Matrícula: ");
        String matricula = teclado.nextLine();

        System.out.print("Distancia (km): ");
        double distancia = teclado.nextDouble();

        Vehiculo vehiculo;

        if (opcion == 1) {
            vehiculo = new Camion(matricula);
        } else {
            vehiculo = new AvionCarga(matricula);
        }

        double tiempo = vehiculo.calcularTiempoViaje(distancia);

        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Matrícula: " + vehiculo.getMatricula());
        System.out.println("Distancia: " + distancia + " km");
        System.out.printf("Tiempo estimado: %.2f horas%n", tiempo);

        teclado.close();
    }
}