package z1;


// Класс Автор
public class Author {
    // Поля класса (инкапсулированы — private)
    private String name;     // Имя автора
    private String email;    // Электронная почта
    private char gender;     // Пол: 'm' — мужской, 'f' — женский

    // Конструктор — вызывается при создании объекта
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        // Проверка: пол должен быть 'm' или 'f'
        if (gender == 'm' || gender == 'f') {
            this.gender = gender;
        } else {
            throw new IllegalArgumentException("Пол должен быть 'm' или 'f'");
        }
    }

    // Геттеры — методы для чтения значений полей
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }

    // Сеттер для email (имя и пол обычно не меняют)
    public void setEmail(String email) {
        this.email = email;
    }

    // Метод toString — возвращает строковое представление объекта
    @Override
    public String toString() {
        return "Author{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gender=" + gender +
                '}';
    }
}