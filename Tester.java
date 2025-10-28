package z3;

public class Tester {
    public static void main(String[] args) {
        // Создаём массив из 3 окружностей
        Circle[] circles = new Circle[3];

        circles[0] = new Circle(new Point(1, 0), 1.6, "red");
        circles[1] = new Circle(new Point(6, 3), 2.5, "blue");
        circles[2] = new Circle(new Point(-1, 7), 1.8, "green");

        int count = circles.length; // Количество элементов

        System.out.println("Массив окружностей (" + count + " шт.):");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + circles[i]);
            System.out.printf("   Длина: %.2f, Площадь: %.2f%n",
                    circles[i].getLength(), circles[i].getArea());
        }
    }
}