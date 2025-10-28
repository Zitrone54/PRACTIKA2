package Tsk2;


        import java.util.ArrayList;
        import java.util.Collections;
        import java.util.Scanner;

public class z2 {
    public static void main(String[] args) {
        // Создаём колоду
        ArrayList<String> deck = new ArrayList<>();
        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + suit);
            }
        }

        // Перетасовать
        Collections.shuffle(deck);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Сколько игроков? ");
        int n = scanner.nextInt();

        if (n * 5 > deck.size()) {
            System.out.println("Недостаточно карт!");
            return;
        }

        // Раздача
        int cardIndex = 0;
        for (int player = 1; player <= n; player++) {
            System.out.println("Игрок " + player + ":");
            for (int i = 0; i < 5; i++) {
                System.out.println(deck.get(cardIndex++));
            }
            System.out.println(); // пустая строка
        }
    }
}