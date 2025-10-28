package z4;

        import java.util.ArrayList;
        import java.util.Scanner;

public class Shop {
    private ArrayList<Computer> computers = new ArrayList<>();

    // Добавить компьютер
    public void addComputer(Computer comp) {
        computers.add(comp);
        System.out.println("Компьютер добавлен: " + comp);
    }

    // Удалить по модели
    public boolean removeComputer(String model) {
        for (int i = 0; i < computers.size(); i++) {
            if (computers.get(i).matchesModel(model)) {
                Computer removed = computers.remove(i);
                System.out.println("Компьютер удалён: " + removed);
                return true;
            }
        }
        System.out.println("Компьютер с моделью '" + model + "' не найден.");
        return false;
    }

    // Поиск по модели
    public Computer findComputer(String model) {
        for (Computer comp : computers) {
            if (comp.matchesModel(model)) {
                return comp;
            }
        }
        return null;
    }

    // Вывод всех компьютеров
    public void listComputers() {
        if (computers.isEmpty()) {
            System.out.println("Магазин пуст.");
        } else {
            System.out.println("Компьютеры в магазине:");
            for (int i = 0; i < computers.size(); i++) {
                System.out.println((i + 1) + ". " + computers.get(i));
            }
        }
    }

    // Интерфейс ввода
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Магазин компьютеров ---");
            System.out.println("1. Добавить компьютер");
            System.out.println("2. Удалить компьютер");
            System.out.println("3. Найти компьютер");
            System.out.println("4. Показать все");
            System.out.println("5. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // съесть \n

            switch (choice) {
                case 1:
                    System.out.print("Бренд: ");
                    String brand = scanner.nextLine();
                    System.out.print("Модель: ");
                    String model = scanner.nextLine();
                    System.out.print("Цена: ");
                    double price = scanner.nextDouble();
                    addComputer(new Computer(brand, model, price));
                    break;
                case 2:
                    System.out.print("Модель для удаления: ");
                    String delModel = scanner.nextLine();
                    removeComputer(delModel);
                    break;
                case 3:
                    System.out.print("Модель для поиска: ");
                    String searchModel = scanner.nextLine();
                    Computer found = findComputer(searchModel);
                    if (found != null) {
                        System.out.println("Найден: " + found);
                    } else {
                        System.out.println("Не найден.");
                    }
                    break;
                case 4:
                    listComputers();
                    break;
                case 5:
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }
}