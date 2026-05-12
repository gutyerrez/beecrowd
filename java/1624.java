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

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();

        while (true) {
            int itemCount = scanner.nextInt();
            if (itemCount == TERMINATOR) break;

            int[] values = new int[itemCount];
            int[] weights = new int[itemCount];
            for (int i = 0; i < itemCount; i++) {
                values[i] = scanner.nextInt();
                weights[i] = scanner.nextInt();
            }

            int capacity = scanner.nextInt();
            output.append(maxKnapsackValue(values, weights, capacity)).append('\n');
        }

        System.out.print(output);
    }

    private static int maxKnapsackValue(int[] values, int[] weights, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < values.length; i++) {
            for (int slot = capacity; slot >= weights[i]; slot--) {
                dp[slot] = Math.max(dp[slot], dp[slot - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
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
