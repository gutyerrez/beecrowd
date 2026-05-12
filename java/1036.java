import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final double FOUR_AC_COEFFICIENT = 4.0;
    private static final double TWO_A_COEFFICIENT = 2.0;
    private static final double ZERO = 0.0;
    private static final String INVALID_MESSAGE = "Impossivel calcular";
    private static final String FIRST_ROOT_FORMAT = "R1 = %.5f%n";
    private static final String SECOND_ROOT_FORMAT = "R2 = %.5f%n";

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        if (a == ZERO) {
            System.out.println(INVALID_MESSAGE);
            return;
        }

        double discriminant = b * b - FOUR_AC_COEFFICIENT * a * c;
        if (discriminant < ZERO) {
            System.out.println(INVALID_MESSAGE);
            return;
        }

        double sqrtDiscriminant = Math.sqrt(discriminant);
        double denominator = TWO_A_COEFFICIENT * a;
        System.out.printf(Locale.US, FIRST_ROOT_FORMAT, (-b + sqrtDiscriminant) / denominator);
        System.out.printf(Locale.US, SECOND_ROOT_FORMAT, (-b - sqrtDiscriminant) / denominator);
    }
}
