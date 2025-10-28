package z7;

public class BookTest {
    public static void main(String[] args) {
        Bookshelf shelf = new Bookshelf(5);
        shelf.addBook(new Book("1", "Ваня", 1959));
        shelf.addBook(new Book("2", "Коля", 1987));
        shelf.addBook(new Book("3", "Степа", 1669));

        System.out.println("Книги на полке:");
        shelf.displayBooks();

        System.out.println("\nСамая ранняя: " + shelf.getEarliestBook());
        System.out.println("Самая поздняя: " + shelf.getLatestBook());

        shelf.sortBooksByYear();
        System.out.println("\nПосле сортировки по году:");
        shelf.displayBooks();
    }
}