
class Node {
    int d;
    Node n;

    Node(int d){
        this.d = d;
    }
}

class Main {
    static Node head;

    static void insert(int x){
        Node t = new Node(x);
        t.n = head;
        head = t;
    }

    static void rev(){
        Node p=null,c=head,n;

        while(c!=null){
            n=c.n;
            c.n=p;
            p=c;
            c=n;
        }

        head=p;
    }

    static void show(){
        Node p=head;
        while(p!=null){
            System.out.print(p.d+" ");
            p=p.n;
        }
        System.out.println();
    }

    public static void main(String[] args){
        insert(10);
        insert(20);
        insert(30);

        show();
        rev();
        show();
    }
}
