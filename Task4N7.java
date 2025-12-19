import java.util.*;

public class Task4N7 {
    static int det(int[][] a) {
        if (a.length == 1) return a[0][0];
        int r = 0;
        for (int k = 0; k < a.length; k++) {
            int[][] m = new int[a.length-1][a.length-1];
            for (int i = 1; i < a.length; i++) {
                int c = 0;
                for (int j = 0; j < a.length; j++)
                    if (j != k) m[i-1][c++] = a[i][j];
            }
            int s = (k % 2 == 0) ? 1 : -1;
            r += s * a[0][k] * det(m);
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("Введіть розмір квадратної матриці:");
        int n = sc.nextInt();

        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = rnd.nextInt(10);

        System.out.println("Матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }

        System.out.println("Введіть номер рядка для мінора (від 0):");
        int r = sc.nextInt();
        System.out.println("Введіть номер стовпця для мінора (від 0):");
        int c = sc.nextInt();

        int[][] m = new int[n-1][n-1];
        int x = 0;
        for (int i = 0; i < n; i++) {
            if (i == r) continue;
            int y = 0;
            for (int j = 0; j < n; j++) {
                if (j == c) continue;
                m[x][y++] = a[i][j];
            }
            x++;
        }

        System.out.println("Мінор:");
        System.out.println(det(m));
    }
}
