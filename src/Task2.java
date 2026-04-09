class QueueTask {
    class Node { int d; Node n; Node(int d){this.d=d;} }

    Node f, r;

    public static void main(String[] args){
        QueueTask q = new QueueTask();

        q.add(1);
        q.add(2);
        q.add(3);

        q.removeEven();

        q.print();   // ✅ OUTPUT
    }

    void add(int x){
        Node a=new Node(x);

        if(r==null){ f=r=a; return; }

        r.n=a;
        r=a;
    }

    void remove(){
        if(f!=null) f=f.n;
        if(f==null) r=null;
    }

    boolean empty(){
        return f==null;
    }

    void clear(){
        f=r=null;
    }

    void print(){
        Node t=f;
        while(t!=null){
            System.out.print(t.d+" ");
            t=t.n;
        }
        System.out.println();
    }

    void removeEven(){
        Node newF=null,newR=null;

        Node t=f;
        while(t!=null){
            if(t.d%2!=0){
                Node a=new Node(t.d);

                if(newR==null){ newF=newR=a; }
                else{ newR.n=a; newR=a; }
            }
            t=t.n;
        }

        f=newF;
        r=newR;
    }
}