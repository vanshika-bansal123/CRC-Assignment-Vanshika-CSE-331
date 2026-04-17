import java.util.Scanner;

public class Q63 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String res = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch>='a'&&ch<='z' || ch>='A'&&ch<='Z'){
                res = res + ch;
            }
        }

        System.out.println(res);
        sc.close();
    }
}
