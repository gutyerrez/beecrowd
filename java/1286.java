import java.io.IOException;
import java.io.InputStream;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int TERMINATOR = 0;
    private static final String SUFFIX = " min.";

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();

        while (true) {
            int requestCount = scanner.nextInt();
            if (requestCount == TERMINATOR) break;

            int capacity = scanner.nextInt();
            int[] dp = new int[capacity + 1];

            for (int i = 0; i < requestCount; i++) {
                int time = scanner.nextInt();
                int pizzas = scanner.nextInt();
                for (int slot = capacity; slot >= pizzas; slot--) {
                    dp[slot] = Math.max(dp[slot], dp[slot - pizzas] + time);
                }
            }

            output.append(dp[capacity]).append(SUFFIX).append('\n');
        }

        System.out.print(output);
    }

    private static class FastScanner {
        private static final int BUFFER_SIZE = 1 << 16;
        private static final int EOF = -1;
        private static final int WHITESPACE_THRESHOLD = ' ';

        private final InputStream in;
        private final byte[] buffer = new byte[BUFFER_SIZE];
        private int pointer;
        private int length;

        FastScanner(InputStream in) {
            this.in = in;
        }

        int read() throws IOException {
            if (pointer >= length) {
                length = in.read(buffer);
                pointer = 0;
                if (length <= 0) return EOF;
            }
            return buffer[pointer++];
        }

        String next() throws IOException {
            StringBuilder builder = new StringBuilder();
            int current;
            do {
                current = read();
            } while (current <= WHITESPACE_THRESHOLD && current != EOF);
            while (current > WHITESPACE_THRESHOLD) {
                builder.append((char) current);
                current = read();
            }
            return builder.toString();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}
