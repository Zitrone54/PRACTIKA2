package Tsk3;

        import java.util.Scanner;

public class z3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку:");
        String line = scanner.nextLine();

        // Разбиваем на слова по пробелам
        String[] words = line.trim().split("\\s+");

        if (line.trim().isEmpty()) {
            System.out.println("Слов: 0");
        } else {
            System.out.println("Слов: " + words.length);
        }
    }
}