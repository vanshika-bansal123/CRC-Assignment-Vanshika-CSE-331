class Node {
    int d;
    Node n;

    Node(int d){
        this.d=d;
    }
}

class Main {
    static Node top;

    static void push(int x){
        Node t=new Node(x);
        t.n=top;
        top=t;
    }

    static void pop(){
        if(top!=null) top=top.n;
    }

    static void show(){
        Node p=top;
        while(p!=null){
            System.out.print(p.d+" ");
            p=p.n;
        }
        System.out.println();
    }

    public static void main(String[] args){
        push(5);
        push(10);
        push(15);
        show();

        pop();
        show();
    }
}
