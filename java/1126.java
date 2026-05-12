import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    private static final double EPSILON = 1e-12;
    private static final int TETRAHEDRON_VERTICES = 4;
    private static final int TRIANGLE_VERTICES = 3;
    private static final int[][] TETRAHEDRON_FACES = {
        {0, 1, 2}, {0, 1, 3}, {0, 2, 3}, {1, 2, 3}
    };
    private static final String DISTANCE_FORMAT = "%.2f%n";

    public static void main(String[] args) throws IOException {

        /**
         * Escreva a sua solução aqui
         * Code your solution here
         * Escriba su solución aquí
         */

        FastScanner scanner = new FastScanner(System.in);
        StringBuilder output = new StringBuilder();
        Locale.setDefault(Locale.US);
        int testCases = scanner.nextInt();

        for (int test = 0; test < testCases; test++) {
            Point[] firstTetrahedron = readTetrahedron(scanner);
            Point[] secondTetrahedron = readTetrahedron(scanner);
            double best = Double.POSITIVE_INFINITY;

            for (int[] firstFace : TETRAHEDRON_FACES) {
                for (int[] secondFace : TETRAHEDRON_FACES) {
                    best = Math.min(best, triangleTriangleDistanceSq(
                        firstTetrahedron[firstFace[0]], firstTetrahedron[firstFace[1]], firstTetrahedron[firstFace[2]],
                        secondTetrahedron[secondFace[0]], secondTetrahedron[secondFace[1]], secondTetrahedron[secondFace[2]]
                    ));
                }
            }

            output.append(String.format(Locale.US, DISTANCE_FORMAT, Math.sqrt(best)));
        }

        System.out.print(output);
    }

    private static Point[] readTetrahedron(FastScanner scanner) throws IOException {
        Point[] vertices = new Point[TETRAHEDRON_VERTICES];
        for (int i = 0; i < TETRAHEDRON_VERTICES; i++) {
            vertices[i] = new Point(scanner.nextDouble(), scanner.nextDouble(), scanner.nextDouble());
        }
        return vertices;
    }

    private static double triangleTriangleDistanceSq(Point a, Point b, Point c, Point p, Point q, Point r) {
        double best = Double.POSITIVE_INFINITY;
        best = Math.min(best, pointTriangleDistanceSq(a, p, q, r));
        best = Math.min(best, pointTriangleDistanceSq(b, p, q, r));
        best = Math.min(best, pointTriangleDistanceSq(c, p, q, r));
        best = Math.min(best, pointTriangleDistanceSq(p, a, b, c));
        best = Math.min(best, pointTriangleDistanceSq(q, a, b, c));
        best = Math.min(best, pointTriangleDistanceSq(r, a, b, c));

        Point[] firstTriangle = { a, b, c };
        Point[] secondTriangle = { p, q, r };
        for (int i = 0; i < TRIANGLE_VERTICES; i++) {
            Point edgeStartA = firstTriangle[i];
            Point edgeEndA = firstTriangle[(i + 1) % TRIANGLE_VERTICES];
            for (int j = 0; j < TRIANGLE_VERTICES; j++) {
                Point edgeStartB = secondTriangle[j];
                Point edgeEndB = secondTriangle[(j + 1) % TRIANGLE_VERTICES];
                best = Math.min(best, segmentSegmentDistanceSq(edgeStartA, edgeEndA, edgeStartB, edgeEndB));
            }
        }
        return best;
    }

    private static double pointTriangleDistanceSq(Point p, Point a, Point b, Point c) {
        Point ab = b.sub(a);
        Point ac = c.sub(a);
        Point ap = p.sub(a);
        double d1 = ab.dot(ap);
        double d2 = ac.dot(ap);
        if (d1 <= 0.0 && d2 <= 0.0) return p.distanceSq(a);

        Point bp = p.sub(b);
        double d3 = ab.dot(bp);
        double d4 = ac.dot(bp);
        if (d3 >= 0.0 && d4 <= d3) return p.distanceSq(b);

        double vc = d1 * d4 - d3 * d2;
        if (vc <= 0.0 && d1 >= 0.0 && d3 <= 0.0) {
            double v = d1 / (d1 - d3);
            return p.distanceSq(a.add(ab.mul(v)));
        }

        Point cp = p.sub(c);
        double d5 = ab.dot(cp);
        double d6 = ac.dot(cp);
        if (d6 >= 0.0 && d5 <= d6) return p.distanceSq(c);

        double vb = d5 * d2 - d1 * d6;
        if (vb <= 0.0 && d2 >= 0.0 && d6 <= 0.0) {
            double w = d2 / (d2 - d6);
            return p.distanceSq(a.add(ac.mul(w)));
        }

        double va = d3 * d6 - d5 * d4;
        if (va <= 0.0 && (d4 - d3) >= 0.0 && (d5 - d6) >= 0.0) {
            double w = (d4 - d3) / ((d4 - d3) + (d5 - d6));
            return p.distanceSq(b.add(c.sub(b).mul(w)));
        }

        Point normal = ab.cross(ac);
        double projection = normal.dot(ap);
        return (projection * projection) / normal.dot(normal);
    }

    private static double segmentSegmentDistanceSq(Point p1, Point q1, Point p2, Point q2) {
        Point d1 = q1.sub(p1);
        Point d2 = q2.sub(p2);
        Point r = p1.sub(p2);
        double a = d1.dot(d1);
        double e = d2.dot(d2);
        double f = d2.dot(r);
        double s;
        double t;

        if (a <= EPSILON && e <= EPSILON) return p1.distanceSq(p2);
        if (a <= EPSILON) {
            s = 0.0;
            t = clampUnit(f / e);
        } else {
            double c = d1.dot(r);
            if (e <= EPSILON) {
                t = 0.0;
                s = clampUnit(-c / a);
            } else {
                double b = d1.dot(d2);
                double denominator = a * e - b * b;
                s = denominator == 0.0 ? 0.0 : clampUnit((b * f - c * e) / denominator);
                t = (b * s + f) / e;
                if (t < 0.0) {
                    t = 0.0;
                    s = clampUnit(-c / a);
                } else if (t > 1.0) {
                    t = 1.0;
                    s = clampUnit((b - c) / a);
                }
            }
        }

        Point closestOnFirst = p1.add(d1.mul(s));
        Point closestOnSecond = p2.add(d2.mul(t));
        return closestOnFirst.distanceSq(closestOnSecond);
    }

    private static double clampUnit(double value) {
        if (value < 0.0) return 0.0;
        if (value > 1.0) return 1.0;
        return value;
    }

    private static class Point {
        final double x;
        final double y;
        final double z;

        Point(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        Point add(Point other) {
            return new Point(x + other.x, y + other.y, z + other.z);
        }

        Point sub(Point other) {
            return new Point(x - other.x, y - other.y, z - other.z);
        }

        Point mul(double scalar) {
            return new Point(x * scalar, y * scalar, z * scalar);
        }

        double dot(Point other) {
            return x * other.x + y * other.y + z * other.z;
        }

        Point cross(Point other) {
            return new Point(
                y * other.z - z * other.y,
                z * other.x - x * other.z,
                x * other.y - y * other.x
            );
        }

        double distanceSq(Point other) {
            double dx = x - other.x;
            double dy = y - other.y;
            double dz = z - other.z;
            return dx * dx + dy * dy + dz * dz;
        }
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

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }
    }
}
