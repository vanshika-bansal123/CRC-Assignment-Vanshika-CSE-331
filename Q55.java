import java.util.*;

class Q55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String t = "";

        for(int i=0;i<s.length();i++){
            t = t + s.charAt(i);
        }

        System.out.println(t);
        sc.close();
    }
}
