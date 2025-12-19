import java.util.Random;

public class Task2N7 {
    public static void main(String[] args) {

        int n = 5, m = 6;
        double[][] a = new double[n][m];
        Random r = new Random();

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = r.nextDouble()*50+1;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (i % 2 == 1 || j % 2 != 0)
                    a[i][j] = Math.sqrt(a[i][j]);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++)
                System.out.printf("%.2f ", a[i][j]);
            System.out.println();
        }
    }
}