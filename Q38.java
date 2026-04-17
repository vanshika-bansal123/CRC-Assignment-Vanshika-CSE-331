import java.util.*;

public class Q38 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int s=0;
        int e=n-1;       
            while(s<e){
            swap(arr,s,e);
            s++;
            e--;
        }
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
    public static void swap(int[] arr,int s,int e){
        int c;
        c=arr[s];
        arr[s]=arr[e];
        arr[e]=c;
        
    }
}
