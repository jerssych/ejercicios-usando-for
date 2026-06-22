import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un texto: ");
        String texto = sc.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if ("aeiouAEIOU".indexOf(letra) != -1) {
                System.out.println(letra);
            }
        }
    }
}