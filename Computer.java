package z4;

public class Computer {
    private String brand;
    private String model;
    private double price;

    public Computer(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Геттеры
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return brand + " " + model + " ($" + price + ")";
    }

    // Метод для поиска по модели
    public boolean matchesModel(String model) {
        return this.model.equalsIgnoreCase(model);
    }
}