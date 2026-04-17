

class Node {
    int d;
    Node n;

    Node(int d){
        this.d = d;
        n = null;
    }
}

class Q73 {
    static Node head;

    static void insert(int x){
        Node t = new Node(x);
        if(head==null) head = t;
        else{
            Node p = head;
            while(p.n!=null) p = p.n;
            p.n = t;
        }
    }

    static void delete(int x){
        if(head==null) return;

        if(head.d==x){
            head = head.n;
            return;
        }

        Node p = head;
        while(p.n!=null){
            if(p.n.d==x){
                p.n = p.n.n;
                return;
            }
            p = p.n;
        }
    }

    static void show(){
        Node p = head;
        while(p!=null){
            System.out.print(p.d+" ");
            p = p.n;
        }
        System.out.println();
    }

    public static void main(String[] args){
        insert(10);
        insert(20);
        insert(30);
        show();

        delete(20);
        show();
    }
}
    
