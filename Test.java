package z1;

public class Test {
    public static void main(String[] args) {
        // Создаём объект класса Author
        Author author = new Author("ВАНЯ", "vanya@mail.com", 'm');

        // Выводим информацию об авторе
        System.out.println("Информация об авторе:");
        System.out.println(author.toString());

        // Меняем email с помощью сеттера
        author.setEmail("new.email@example.com");
        System.out.println("\nПосле изменения email:");
        System.out.println("Email: " + author.getEmail());
    }
}