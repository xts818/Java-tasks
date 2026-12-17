import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class Task8Swing extends JFrame {
    private final JTable table = new JTable();
    private final JTextArea resultArea = new JTextArea(5, 30);
    public Task8Swing() {
        super("Квадраты 2 x 2");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JButton load = new JButton("Загрузить");
        JButton save = new JButton("Сохранить");
        JButton find = new JButton("Найти квадраты");
        JPanel buttons = new JPanel();
        buttons.add(load);
        buttons.add(save);
        buttons.add(find);
        resultArea.setEditable(false);
        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);
        load.addActionListener(e -> fileAction(false));
        save.addActionListener(e -> fileAction(true));
        find.addActionListener(e -> findSquares());
        showMatrix(new int[][]{{1, 3, 3, 3, 5, 2}, {3, 3, 3, 3, 5, 3},
                {1, 3, 3, 4, 4, 3}, {4, 5, 4, 4, 4, 1}});
        setSize(650, 450);
        setLocationRelativeTo(null);
    }
    private void fileAction(boolean save) {
        JFileChooser chooser = new JFileChooser();
        int answer = save ? chooser.showSaveDialog(this) : chooser.showOpenDialog(this);
        if (answer != JFileChooser.APPROVE_OPTION) return;
        try {
            String file = chooser.getSelectedFile().getPath();
            if (save) {
                Task8Logic.writeMatrix(file, readTable());
            } else {
                showMatrix(Task8Logic.readMatrix(file));
                resultArea.setText("");
            }
        } catch (Exception e) {
            showError(e);
        }
    }
    private void findSquares() {
        try {
            resultArea.setText(Task8Logic.coordinatesToString(
                    Task8Logic.findSquares(readTable())));
        } catch (Exception e) {
            showError(e);
        }
    }
    private void showMatrix(int[][] matrix) {
        DefaultTableModel model = new DefaultTableModel(matrix.length, matrix[0].length);
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                model.setValueAt(matrix[r][c], r, c);
            }
        }
        table.setModel(model);
    }
    private int[][] readTable() {
        if (table.isEditing()) table.getCellEditor().stopCellEditing();
        int[][] matrix = new int[table.getRowCount()][table.getColumnCount()];
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                try {
                    matrix[r][c] = Integer.parseInt(table.getValueAt(r, c).toString().trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("В ячейке (" + r + ", " + c + ") нужно число");
                }
            }
        }
        return matrix;
    }
    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task25Swing().setVisible(true));
    }
}