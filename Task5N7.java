import java.util.*;

public class Task5N7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("Введіть розмір квадратної матриці:");
        int n = sc.nextInt();

        int[][] a = new int[n][n];
        int[][] t = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                a[i][j] = rnd.nextInt(20) - 10;
                t[j][i] = a[i][j];
            }

        System.out.println("Транспонована матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(t[i][j] + " ");
            System.out.println();
        }
    }
}
