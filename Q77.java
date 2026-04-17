class Main {
    static int a[]=new int[100];
    static int f=0,r=-1;

    static void add(int x){
        a[++r]=x;
    }

    static void remove(){
        if(f<=r) f++;
    }

    static void show(){
        for(int i=f;i<=r;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        add(1);
        add(2);
        add(3);
        show();

        remove();
        show();
    }
}
