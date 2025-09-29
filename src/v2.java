import java.util.Scanner;

public class v2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Введення кількості точок
        System.out.print("Введіть кількість точок: ");
        int n = sc.nextInt();

        // Масив масивів: для кожної точки зберігаємо [x, y]
        double[][] points = new double[n][2];

        // Зчитування координат
        for (int i = 0; i < n; i++) {
            System.out.print("Введіть координати точки " + (i + 1) + " (x y): ");
            points[i][0] = sc.nextDouble(); // x
            points[i][1] = sc.nextDouble(); // y
        }

        // Пошук точки з найбільшою відстанню від початку координат
        double maxDist = 0;
        int indexMax = 0;

        for (int i = 0; i < n; i++) {
            double x = points[i][0];
            double y = points[i][1];
            double dist = Math.sqrt(x * x + y * y);
            if (dist > maxDist) {
                maxDist = dist;
                indexMax = i;
            }
        }

        // Вивід результату
        System.out.printf(
                "Точка з найбільшою відстанню від початку координат: (%.2f, %.2f)%n",
                points[indexMax][0], points[indexMax][1]
        );
        System.out.printf("Відстань: %.3f%n", maxDist);

        sc.close();
    }
}
