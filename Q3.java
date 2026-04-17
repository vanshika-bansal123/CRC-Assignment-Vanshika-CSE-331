import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
         Scanner st = new Scanner(System.in);
        System.out.println("enter integer");
        int a=st.nextInt();
        int b=st.nextInt();
        int c=0;
        c=a;
        a=b;
        b=c;
        System.out.println("After swapping:"+a+" "+b);
        st.close();
    }
}
