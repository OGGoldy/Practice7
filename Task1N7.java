public class Task1N7 {
    public static void main(String[] args) {
        int r = 5;
        int[][] p = new int[r][];

        for (int i = 0; i < r; i++) {
            p[i] = new int[i + 1];
            for (int j = 0; j < p[i].length; j++) {
                p[i][j] = (int) (Math.random() * 100);
            }
        }

        System.out.println("Normal:");
        for (int i = 0; i < p.length; i++) {
            for (int j = 0; j < p[i].length; j++)
                System.out.print(p[i][j] + " ");
            System.out.println();
        }

        System.out.println("\nReverse:");
        for (int i = p.length - 1; i >= 0; i--) {
            for (int j = p[i].length - 1; j >= 0; j--)
                System.out.print(p[i][j] + " ");
            System.out.println();
        }
    }
}