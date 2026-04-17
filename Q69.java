import java.util.*;

class Q69 {

    static void hanoi(int n,char s,char h,char d){
        if(n==1){
            System.out.println(s+" -> "+d);
            return;
        }

        hanoi(n-1,s,d,h);
        System.out.println(s+" -> "+d);
        hanoi(n-1,h,s,d);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        hanoi(n,'A','B','C');
        sc.close();
    }
}