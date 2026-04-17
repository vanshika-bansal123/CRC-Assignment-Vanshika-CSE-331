import java.util.*;

class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

        Stack<Character> st=new Stack<>();
        boolean ok=true;

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c=='('||c=='{'||c=='[') st.push(c);
            else{
                if(st.isEmpty()){ ok=false; break; }
                char t=st.pop();

                if(c==')'&&t!='(') ok=false;
                if(c=='}'&&t!='{') ok=false;
                if(c==']'&&t!='[') ok=false;
            }
        }

        if(!st.isEmpty()) ok=false;

        if(ok) System.out.println("Balanced");
        else System.out.println("Not Balanced");
        sc.close();
    }
}
