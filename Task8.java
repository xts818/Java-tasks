import java.util.List;
public class Task8 {
    public static class InputArgs {
        String inputFile, outputFile;
        InputArgs(String inputFile, String outputFile) {
            this.inputFile = inputFile;
            this.outputFile = outputFile;
        }
    }
    public static InputArgs parseCmdArgs(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Укажите: java Task25 input.txt output.txt");
        }
        return new InputArgs(args[0], args[1]);
    }
    public static void main(String[] args) {
        try {
            InputArgs a = parseCmdArgs(args);
            int[][] matrix = Task8Logic.readMatrix(a.inputFile);
            List<int[]> squares = Task8Logic.findSquares(matrix);
            Task8Logic.writeCoordinates(a.outputFile, squares);
            System.out.println("Готово: " + a.outputFile);
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
}

