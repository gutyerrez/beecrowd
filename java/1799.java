import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final String START_LABEL = "Entrada";
    private static final String CHEESE_LABEL = "*";
    private static final String EXIT_LABEL = "Saida";
    private static final int UNVISITED = -1;
    private static final int UNREACHABLE_DISTANCE = 0;

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        scanner.nextInt();
        int edgeCount = scanner.nextInt();
        Map<String, Integer> labelToId = new HashMap<>();
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < edgeCount; i++) {
            int a = resolveId(scanner.next(), labelToId, graph);
            int b = resolveId(scanner.next(), labelToId, graph);
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        int start = resolveId(START_LABEL, labelToId, graph);
        int cheese = resolveId(CHEESE_LABEL, labelToId, graph);
        int exit = resolveId(EXIT_LABEL, labelToId, graph);
        System.out.println(shortestPath(start, cheese, graph) + shortestPath(cheese, exit, graph));
    }

    private static int resolveId(String label, Map<String, Integer> labelToId, ArrayList<ArrayList<Integer>> graph) {
        Integer existing = labelToId.get(label);
        if (existing != null) return existing;
        int next = labelToId.size();
        labelToId.put(label, next);
        graph.add(new ArrayList<>());
        return next;
    }

    private static int shortestPath(int source, int target, ArrayList<ArrayList<Integer>> graph) {
        int[] distances = new int[graph.size()];
        Arrays.fill(distances, UNVISITED);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        distances[source] = 0;
        queue.add(source);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            if (node == target) return distances[node];
            for (int neighbor : graph.get(node)) {
                if (distances[neighbor] == UNVISITED) {
                    distances[neighbor] = distances[node] + 1;
                    queue.add(neighbor);
                }
            }
        }

        return UNREACHABLE_DISTANCE;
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
