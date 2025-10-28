package z6;

// Класс для тестирования работы класса Circle
public class CircleTest {
    public static void main(String[] args) {
        // Создаём две окружности
        Circle c1 = new Circle(1.0, 66.0, 36.0, "red");
        Circle c2 = new Circle(11.0, 2.0, 5.0, "blue");

        // Выводим информацию об окружностях
        System.out.println("Circle 1: " + c1);
        System.out.println("Circle 2: " + c2);

        // Выводим длину и площадь каждой окружности
        System.out.printf("Circle 1 - Length: %.2f, Area: %.2f%n", c1.getLength(), c1.getArea());
        System.out.printf("Circle 2 - Length: %.2f, Area: %.2f%n", c2.getLength(), c2.getArea());

        // Сравниваем окружности по радиусу
        int comparison = c1.compareTo(c2);
        if (comparison < 0) {
            System.out.println("Circle 1 is smaller than Circle 2");
        } else if (comparison > 0) {
            System.out.println("Circle 1 is larger than Circle 2");
        } else {
            System.out.println("Circle 1 and Circle 2 have equal radius");
        }
    }
}