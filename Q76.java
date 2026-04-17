
class Main {
    static int a[]=new int[100];
    static int top=-1;

    static void push(int x){
        a[++top]=x;
    }

    static void pop(){
        if(top>=0) top--;
    }

    static void show(){
        for(int i=top;i>=0;i--){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        push(10);
        push(20);
        push(30);
        show();

        pop();
        show();
    }
}
