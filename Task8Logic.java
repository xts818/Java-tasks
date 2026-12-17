import java.io.*;
import java.util.*;
public class Task8Logic {
    public static List<int[]> findSquares(int[][] matrix) {
        List<int[]> result = new ArrayList<>();
        for (int r = 0; r < matrix.length - 1; r++) {
            for (int c = 0; c < matrix[r].length - 1; c++) {
                if (isSquare2x2(matrix, r, c)) {
                    result.add(new int[]{r, c});
                }
            }
        }
        return result;
    }
    private static boolean isSquare2x2(int[][] a, int r, int c) {
        return a[r][c] == a[r][c + 1]
                && a[r][c] == a[r + 1][c]
                && a[r][c] == a[r + 1][c + 1];
    }
    public static int[][] readMatrix(String file) throws IOException {
        try (Scanner in = new Scanner(new File(file))) {
            int rows = in.nextInt(), columns = in.nextInt();
            int[][] matrix = new int[rows][columns];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    matrix[r][c] = in.nextInt();
                }
            }
            return matrix;
        } catch (NoSuchElementException e) {
            throw new IOException("Неверный формат входного файла");
        }
    }
    public static void writeCoordinates(String file, List<int[]> coordinates) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(file))) {
            for (int[] p : coordinates) {
                out.println("(R: " + p[0] + ", C: " + p[1] + ")");
            }
        }
    }
    public static void writeMatrix(String file, int[][] matrix) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(file))) {
            out.println(matrix.length + " " + matrix[0].length);
            for (int[] row : matrix) {
                for (int value : row) {
                    out.print(value + " ");
                }
                out.println();
            }
        }
    }
    public static String coordinatesToString(List<int[]> coordinates) {
        if (coordinates.isEmpty()) return "Квадраты 2 x 2 не найдены";
        StringBuilder text = new StringBuilder();
        for (int[] p : coordinates) {
            text.append("(R: ").append(p[0]).append(", C: ").append(p[1]).append(")\n");
        }
        return text.toString();
    }
}