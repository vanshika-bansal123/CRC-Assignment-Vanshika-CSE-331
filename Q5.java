import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
         Scanner st = new Scanner(System.in);
        System.out.println("enter temp in celsius");
        float c= st.nextFloat();
        double f=((c*1.8)+32);
        System.out.println("Temp in fahrenheit:"+f);

          System.out.println("enter temp in fahrenheit");
        float d= st.nextFloat();
        double k=((d-32)/1.8);
         System.out.println("Temp in celsius:"+k);

         st.close();
    }
}
