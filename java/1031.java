import java.io.IOException;
import java.io.InputStream;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int SURVIVOR_POSITION = 13;
    private static final int CIRCLE_TERMINATOR = 0;
    private static final int POSITION_OFFSET = 2;
    private static final int FIRST_STEP = 1;

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();

        while (true) {
            int circleSize = scanner.nextInt();
            if (circleSize == CIRCLE_TERMINATOR) break;
            output.append(findStepForSurvivor(circleSize)).append('\n');
        }

        System.out.print(output);
    }

    private static int findStepForSurvivor(int circleSize) {
        int step = FIRST_STEP;
        while (josephusSurvivor(circleSize, step) != SURVIVOR_POSITION) {
            step++;
        }
        return step;
    }

    private static int josephusSurvivor(int circleSize, int step) {
        int position = 0;
        for (int size = 1; size <= circleSize - 1; size++) {
            position = (position + step) % size;
        }
        return position + POSITION_OFFSET;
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
