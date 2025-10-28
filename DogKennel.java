package z5;

public class DogKennel {
    public static void main(String[] args) {
        // Массив собак
        Dog[] dogs = new Dog[3];
        dogs[0] = new Dog("1", 9);
        dogs[1] = new Dog("2", 5);
        dogs[2] = new Dog("3", 6);

        System.out.println("Собаки в питомнике:");
        for (Dog dog : dogs) {
            System.out.println(dog);
        }
    }
}