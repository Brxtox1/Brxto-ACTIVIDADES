import java.util.Random;

public class ClasificarNumeros {

    public static void main(String[] args) {
        int[] original = new int[10];
        Random random = new Random();

        for (int i = 0; i < original.length; i++) {
            original[i] = random.nextInt(100) + 1;
        }
        int[] pares = new int[10];
        int[] impares = new int[10];

        int contadorPares = 0;
        int contadorImpares = 0;

        for (int i = 0; i < original.length; i++) {
            if (original[i] % 2 == 0) {
                pares[contadorPares] = original[i];
                contadorPares++;
            }
            else {
                impares[contadorImpares] = original[i];
                contadorImpares++;
            }
        }
        System.out.println("Arreglo");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.println("Arreglo de Pares:");
        for (int i = 0; i < contadorPares; i++) {
            System.out.print(pares[i] + " ");
        }
        System.out.println("Arreglo de Impares:");
        for (int i = 0; i < contadorImpares; i++) {
            System.out.print(impares[i] + " ");
        }
    }
}