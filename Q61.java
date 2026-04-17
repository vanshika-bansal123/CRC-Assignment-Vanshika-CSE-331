import java.util.Scanner;

public class Q61 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String low = "";
        String up = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch>='A'&&ch<='Z'){
                low = low + (char)(ch + 32);
            } else {
                low = low + ch;
            }

            if(ch>='a'&&ch<='z'){
                up = up + (char)(ch - 32);
            } else {
                up = up + ch;
            }
        }

        System.out.println(low);
        System.out.println(up);
        sc.close();
    }
}
