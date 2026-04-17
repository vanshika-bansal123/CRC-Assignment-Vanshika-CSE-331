import java.util.Scanner;

public class Q57 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();

        boolean same = true;

        if(a.length() != b.length()){
            same = false;
        } else {
            for(int i=0;i<a.length();i++){
                if(a.charAt(i) != b.charAt(i)){
                    same = false;
                    break;
                }
            }
        }

        if(same) System.out.println("Equal");
        else System.out.println("Not Equal");
        sc.close();
    }
}
