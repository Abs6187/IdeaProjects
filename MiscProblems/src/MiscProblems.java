public class MiscProblems {
    static void swap(int a,int b){
        System.out.println("Original value before swap");
        System.out.println("a: "+ a);
        System.out.println("b: "+ b);
        a=a+b;
        b=a-b;
        a=a-b;


        System.out.println("Original value after swap");
        System.out.println("a: "+ a);
        System.out.println("b: "+ b);


    }
    static void printarray(int[] arr){
        for(int i=0; i< arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static int[] reversearray(int[] arr){
        int n = arr.length;
        int[] ans =new int [n];
        int j =0 ;

        for(int i=n-1; i>=0; i--) ans[j++] = arr[i];
        return ans;
    }

    public static void main(String[] args) {
        int a = 9;
        int b = 4;
         int[] arr ={1, 2 ,4 ,3 ,5};
         int[] ans = reversearray(arr);
         printarray(ans);
         }
    }
