package z5;

public class Dog {
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // Возраст в "человеческих" годах
    public int getHumanAge() {
        return age * 7;
    }

    @Override
    public String toString() {
        return "Собака: " + name + ", возраст: " + age + " (человеческий: " + getHumanAge() + ")";
    }
}