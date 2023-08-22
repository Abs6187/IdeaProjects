package Strings;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            String str = "*****************";
            for (int i = 0; i < 8; i++) {
                for (int j = i + 1; j <= 9; j++)
                        System.out.println(str.substring(i,j) + "" );
                }
            }
        }
    }
