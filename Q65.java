import java.util.*;

class Q65 {

    static boolean prime(int n){
        if(n<=1) return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0) return false;
        }
        return true;
    }

    static boolean arm(int n){
        int t=n,s=0;
        while(t>0){
            int d=t%10;
            s += d*d*d;
            t/=10;
        }
        return s==n;
    }

    static boolean perfect(int n){
        int s=0;
        for(int i=1;i<n;i++){
            if(n%i==0) s+=i;
        }
        return s==n;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        if(prime(n)) System.out.println("Prime");
        if(arm(n)) System.out.println("Armstrong");
        if(perfect(n)) System.out.println("Perfect");
        sc.close();
    }
}
