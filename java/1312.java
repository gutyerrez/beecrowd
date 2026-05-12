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
            int size = scanner.nextInt();
            if (size == TERMINATOR) break;
            output.append(maxTriangleSum(readTriangle(scanner, size))).append('\n');
        }

        System.out.print(output);
    }

    private static long[][] readTriangle(FastScanner scanner, int size) throws IOException {
        long[][] rows = new long[size][];
        for (int row = 0; row < size; row++) {
            rows[row] = new long[row + 1];
            for (int col = 0; col <= row; col++) {
                rows[row][col] = scanner.nextLong();
            }
        }
        return rows;
    }

    private static long maxTriangleSum(long[][] rows) {
        int size = rows.length;
        long[] previousColumnDp = null;
        long answer = 0;

        for (int col = 0; col < size; col++) {
            int columnLength = size - col;
            long[] currentColumnDp = new long[columnLength + 1];
            long prefix = 0;

            for (int depth = 1; depth <= columnLength; depth++) {
                prefix += rows[col + depth - 1][col];
                long contribution = previousColumnDp == null ? 0 : previousColumnDp[depth];
                currentColumnDp[depth] = prefix + contribution;
            }

            for (int depth = columnLength - 1; depth >= 1; depth--) {
                currentColumnDp[depth] = Math.max(currentColumnDp[depth], currentColumnDp[depth + 1]);
            }

            for (int depth = 1; depth <= columnLength; depth++) {
                if (currentColumnDp[depth] > answer) {
                    answer = currentColumnDp[depth];
                }
            }

            previousColumnDp = currentColumnDp;
        }

        return answer;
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
