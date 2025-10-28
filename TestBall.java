package z2;

public class TestBall {
    public static void main(String[] args) {
        Ball ball = new Ball(5.0, 3.0, 5.0, "red");
        System.out.println("Исходное положение мяча:");
        System.out.println(ball);

        // Перемещаем мяч на (10, 20)
        ball.move(10, 20);
        System.out.println("\nПосле перемещения:");
        System.out.println(ball);
    }
}