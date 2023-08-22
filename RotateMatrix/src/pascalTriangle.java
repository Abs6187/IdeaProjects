import java.util.Scanner;

public class pascalTriangle {
   public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j] + "  ");
            }
            System.out.println();
        }
    }


    static int[][] pascal(int n) {
        int[][] ans = new int [n][];

        for (int i = 0; i < n; i++) {
            ans[i] = new int[i + 1];
            ans[i][0] = ans[i][i];

            for (int j = 0; j < i; j++) {
                ans[i][j] = ans[i - 1][j] + ans[i - 1][j-1];

            }
        }
        return ans;
    }


    public static void Main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Rows and Columns");
        int n = sc.nextInt();

        int[][] ans = pascal(n);

        printMatrix(ans);
    }
}