import java.util.Scanner;

public class TransposeMatrix {

    static void printMatrix(int[][] matrix){
        
        for(int i=0; i< matrix.length; i++){
            for(int j=0; j< matrix[i].length; j++){
                System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number number of Rows and column of matrix");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix =new int[r][c];
        int totalElements = r*c;
        System.out.println("Enter "+ totalElements +" Values");
        for (int i= 0; i<r ;  i++){
            for (int j =0; j<c; j++){
                matrix[i][j] = sc.nextInt();

            }
            }
        System.out.println("Input Matrix");
        printMatrix(matrix);


        System.out.println("Transpose of Matrix");
    }
}