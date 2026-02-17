import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        int[] numeros = {15, 28, 7, 42, 13}; 
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("¿Qué número quieres buscar? ");
        int buscado = entrada.nextInt();
        
        if (numeros[0] == buscado) {
            System.out.println("¡Lo encontré en la posición 0!");
        } else if (numeros[1] == buscado) {
            System.out.println("¡Lo encontré en la posición 1!");
        } else if (numeros[2] == buscado) {
            System.out.println("¡Lo encontré en la posición 2!");
        } else if (numeros[3] == buscado) {
            System.out.println("¡Lo encontré en la posición 3!");
        } else if (numeros[4] == buscado) {
            System.out.println("¡Lo encontré en la posición 4!");
        } else {
            System.out.println("Ese número no está en la lista.");
        }
    }
}
