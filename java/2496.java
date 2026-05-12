import java.io.IOException;
import java.io.InputStream;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int MAX_MISMATCHES_FOR_CHANCE = 3;
    private static final char ALPHABET_START = 'A';
    private static final String CHANCE_MESSAGE = "There are the chance.";
    private static final String NO_CHANCE_MESSAGE = "There aren't the chance.";

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();
        int testCases = scanner.nextInt();

        for (int testCase = 0; testCase < testCases; testCase++) {
            int length = scanner.nextInt();
            String sequence = scanner.next();
            output.append(verdictFor(length, sequence)).append('\n');
        }

        System.out.print(output);
    }

    private static String verdictFor(int length, String sequence) {
        int mismatches = countMismatches(length, sequence);
        return mismatches < MAX_MISMATCHES_FOR_CHANCE ? CHANCE_MESSAGE : NO_CHANCE_MESSAGE;
    }

    private static int countMismatches(int length, String sequence) {
        int mismatches = 0;
        for (int i = 0; i < length; i++) {
            if (sequence.charAt(i) - ALPHABET_START != i) mismatches++;
        }
        return mismatches;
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
