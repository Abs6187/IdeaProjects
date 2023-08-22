import java.util.Scanner;

public class Mutiples{
    Scanner sc = new Scanner(System.in);

    static int printMultiples(int n, int k){

    return printMultiples( n, k-1);
        System.out.println("n*k")
    }

    public Mutiples(String[] ignoredArgs) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        printMultiples(n, k);
    }
}
