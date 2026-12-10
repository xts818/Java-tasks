import java.util.Scanner;

public class Task11 {
    public static String transliterate(String text) {
        String russian = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
        String[] english = {
                "a", "b", "v", "g", "d", "e", "e", "zh", "z", "i", "i",
                "k", "l", "m", "n", "o", "p", "r", "s", "t", "u", "f",
                "kh", "ts", "ch", "sh", "shch", "ie", "y", "", "e", "iu", "ia"
        };

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char original = text.charAt(i);
            char small = Character.toLowerCase(original);
            int position = russian.indexOf(small);

            if (position == -1) {
                result.append(original);
            } else {
                String replacement = english[position];
                if (Character.isUpperCase(original) && !replacement.isEmpty()) {
                    replacement = replacement.substring(0, 1).toUpperCase()
                            + replacement.substring(1);
                }
                result.append(replacement);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст: ");
        String text = scanner.nextLine();
        String result = transliterate(text);
        System.out.println("Результат: " + result);
    }
}