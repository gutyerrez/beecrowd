import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int ODD_PARITY_MASK = 1;

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        int total = scanner.nextInt();
        ArrayList<Integer> evens = new ArrayList<>();
        ArrayList<Integer> odds = new ArrayList<>();

        for (int i = 0; i < total; i++) {
            int value = scanner.nextInt();
            if ((value & ODD_PARITY_MASK) == 0) {
                evens.add(value);
            } else {
                odds.add(value);
            }
        }

        Collections.sort(evens);
        odds.sort(Collections.reverseOrder());

        StringBuilder output = new StringBuilder();
        for (int value : evens) output.append(value).append('\n');
        for (int value : odds) output.append(value).append('\n');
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
