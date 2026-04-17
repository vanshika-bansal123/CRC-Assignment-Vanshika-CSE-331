import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
         Scanner st = new Scanner(System.in);
        System.out.println("enter integer");
        int a=st.nextInt();
        int b=st.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping:"+a+" "+b);
        st.close();
    }
}
