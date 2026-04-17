class Node {
    int d;
    Node p,n;

    Node(int d){
        this.d=d;
    }
}

class Main {
    static Node head;

    static void insert(int x){
        Node t=new Node(x);
        if(head==null) head=t;
        else{
            Node q=head;
            while(q.n!=null) q=q.n;
            q.n=t;
            t.p=q;
        }
    }

    static void show(){
        Node q=head;
        while(q!=null){
            System.out.print(q.d+" ");
            q=q.n;
        }
        System.out.println();
    }

    public static void main(String[] args){
        insert(1);
        insert(2);
        insert(3);
        show();
    }
}
