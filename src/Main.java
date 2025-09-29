import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        // ===== 1. Опрацювання масиву дійсних чисел =====
        System.out.print("Введіть кількість елементів масиву: ");
        int n = sc.nextInt();
        double[] arr = new double[n];

        System.out.println("Введіть " + n + " дійсних чисел:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
        }

        // Знаходження мінімального та максимального елементів для визначення діапазону
        double min = arr[0], max = arr[0];
        for (double v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        System.out.println("Діапазон значень елементів масиву: від " + min + " до " + max);

        // ===== 2. Табулювання функції y = ((x - 5)*(x + 5)) / x =====
        System.out.println("\nТабулювання функції y = ((x - 5)*(x + 5)) / x");
        System.out.println("x\t\t y");
        for (double x = -5; x <= 5; x += 0.5) {
            if (x == 0) { // уникаємо ділення на нуль
                System.out.println("x = 0  ->  значення не визначене");
            } else {
                double y = ((x - 5) * (x + 5)) / x;
                System.out.printf("%.1f\t %.3f%n", x, y);
            }
        }

        sc.close();
    }
}

