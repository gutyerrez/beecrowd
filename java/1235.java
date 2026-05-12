import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int HALF_DIVISOR = 2;

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int lineCount = Integer.parseInt(reader.readLine().trim());
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < lineCount; i++) {
            output.append(reverseEachHalf(reader.readLine())).append('\n');
        }

        System.out.print(output);
    }

    private static String reverseEachHalf(String text) {
        int midpoint = text.length() / HALF_DIVISOR;
        StringBuilder reversedFirst = new StringBuilder(text.substring(0, midpoint)).reverse();
        StringBuilder reversedSecond = new StringBuilder(text.substring(midpoint)).reverse();
        return reversedFirst.append(reversedSecond).toString();
    }
}
