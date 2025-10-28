package z6;

    // Класс Circle описывает окружность на плоскости
    public class Circle {
        // Поля класса: координаты центра, радиус и цвет
        private double x;        // координата X центра
        private double y;        // координата Y центра
        private double radius;   // радиус окружности
        private String color;    // цвет окружности

        // Конструктор: инициализирует все поля при создании объекта
        public Circle(double x, double y, double radius, String color) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.color = color;
        }

        // Геттеры: методы для получения значений полей
        public double getX() { return x; }
        public double getY() { return y; }
        public double getRadius() { return radius; }
        public String getColor() { return color; }

        // Сеттеры: методы для изменения значений полей
        public void setX(double x) { this.x = x; }
        public void setY(double y) { this.y = y; }
        public void setRadius(double radius) { this.radius = radius; }
        public void setColor(String color) { this.color = color; }

        // Метод для вычисления длины окружности: L = 2 * π * r
        public double getLength() {
            return 2 * Math.PI * radius;
        }

        // Метод для вычисления площади круга: S = π * r^2
        public double getArea() {
            return Math.PI * radius * radius;
        }

        // Метод для сравнения двух окружностей по радиусу
        // Возвращает:
        //   1, если текущая окружность больше другой
        //  -1, если меньше
        //   0, если радиусы равны
        public int compareTo(Circle other) {
            if (this.radius > other.radius) {
                return 1;
            } else if (this.radius < other.radius) {
                return -1;
            } else {
                return 0;
            }
        }

        // Переопределённый метод toString() для удобного вывода объекта
        @Override
        public String toString() {
            return "Circle{x=" + x + ", y=" + y + ", radius=" + radius + ", color='" + color + "'}";
        }
    }