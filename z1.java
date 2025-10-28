package Tsk1;


public class z1 {
    public static void main(String[] args) {
        String[] arr = {"стул", "стол", "комод", "шкаф", "окно"};
        System.out.println("Исходный массив:");
        printArray(arr);

        // Разворачиваем
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            String temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        System.out.println("\nРазвёрнутый массив:");
        printArray(arr);
    }

    public static void printArray(String[] arr) {
        for (String s : arr) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}