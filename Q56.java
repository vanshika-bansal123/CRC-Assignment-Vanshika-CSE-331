import java.util.*;

class Q56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();

        String res = a;

        for(int i=0;i<b.length();i++){
            res = res + b.charAt(i);
        }

        System.out.println(res);
        sc.close();
    }
}
