import java.util.Scanner;

public class Task3N7 {
    static int det(int[][] a) {
        int n = a.length;
        if (n == 1) return a[0][0];
        if (n == 2) return a[0][0]*a[1][1]-a[0][1]*a[1][0];
        int r = 0;
        for (int k = 0; k < n; k++) {
            int[][] m = new int[n-1][n-1];
            for (int i = 1; i < n; i++) {
                int c = 0;
                for (int j = 0; j < n; j++)
                    if (j != k) m[i-1][c++] = a[i][j];
            }
            int s = (k % 2 == 0) ? 1 : -1;
            r += s * a[0][k] * det(m);
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[5][5];
        System.out.println("Введіть 25 цілих чисел для матриці 5x5:");
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                a[i][j] = sc.nextInt();
        System.out.println("Визначник матриці:");
        System.out.println(det(a));
    }
}
