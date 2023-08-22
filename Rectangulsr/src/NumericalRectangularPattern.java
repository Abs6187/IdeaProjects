import java.util.Scanner;
public class NumericalRectangularPattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();

        for(int i=1;i<=r; i++){
            for(int j=i;j<=r; j++){
                System.out.print(j);
            }
            int k=1;
            while (k<=i-1) {
                System.out.print(k);
                k++;
            }
            System.out.println();
        }
    }
}
