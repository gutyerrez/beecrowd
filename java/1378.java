import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final int TERMINATOR = 0;
    private static final long PAIRS_DIVISOR = 2L;

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();

        while (true) {
            int pointCount = scanner.nextInt();
            if (pointCount == TERMINATOR) break;

            long[] x = new long[pointCount];
            long[] y = new long[pointCount];
            for (int i = 0; i < pointCount; i++) {
                x[i] = scanner.nextLong();
                y[i] = scanner.nextLong();
            }

            output.append(countIsoscelesTriples(pointCount, x, y)).append('\n');
        }

        System.out.print(output);
    }

    private static long countIsoscelesTriples(int pointCount, long[] x, long[] y) {
        long answer = 0;
        long[] squaredDistances = new long[pointCount - 1];

        for (int apex = 0; apex < pointCount; apex++) {
            int distanceCursor = 0;
            for (int other = 0; other < pointCount; other++) {
                if (apex == other) continue;
                long dx = x[apex] - x[other];
                long dy = y[apex] - y[other];
                squaredDistances[distanceCursor++] = dx * dx + dy * dy;
            }
            Arrays.sort(squaredDistances);
            answer += pairsFromGroups(squaredDistances);
        }

        return answer;
    }

    private static long pairsFromGroups(long[] sortedDistances) {
        long total = 0;
        long groupSize = 1;
        for (int i = 1; i < sortedDistances.length; i++) {
            if (sortedDistances[i] == sortedDistances[i - 1]) {
                groupSize++;
            } else {
                total += groupSize * (groupSize - 1) / PAIRS_DIVISOR;
                groupSize = 1;
            }
        }
        total += groupSize * (groupSize - 1) / PAIRS_DIVISOR;
        return total;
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

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}
