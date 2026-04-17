import java.util.Scanner;

public class Q44 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        System.out.print("Enter number for search: ");
        int d = sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==d){
                System.out.println("element found at"+i+"index");
                break;
            }
        }
        sc.close();
    }
}
