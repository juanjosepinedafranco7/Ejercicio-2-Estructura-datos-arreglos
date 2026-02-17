import java.util.Scanner; 

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] calificaciones = new double[4]; 
        double suma = 0;

        System.out.println("Ingresa 4 calificaciones:");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.print("Calificación " + (i+1) + ": ");
            calificaciones[i] = entrada.nextDouble();
            suma += calificaciones[i]; 
        }

        double promedio = suma / calificaciones.length;
        System.out.println("El promedio es: " + promedio);
        entrada.close();
    }
}
