class StackTask {
    class Node { double d; Node n; Node(double d){this.d=d;} }

    Node top;

    public static void main(String[] args){
        StackTask s = new StackTask();

        s.push(1);
        s.push(5);
        s.push(3);

        s.removeLessThanAvg();

        s.print();   // ✅ OUTPUT
    }

    void push(double x){
        Node a = new Node(x);
        a.n = top;
        top = a;
    }

    void pop(){
        if(top!=null) top = top.n;
    }

    boolean empty(){
        return top==null;
    }

    void clear(){
        top = null;
    }

    void print(){
        Node t = top;
        while(t!=null){
            System.out.print(t.d+" ");
            t=t.n;
        }
        System.out.println();
    }

    void removeLessThanAvg(){
        double sum=0; int c=0;
        Node t=top;

        while(t!=null){ sum+=t.d; c++; t=t.n; }

        double avg = sum/c;

        Node newTop = null;

        t=top;
        while(t!=null){
            if(t.d >= avg){
                Node a = new Node(t.d);
                a.n = newTop;
                newTop = a;
            }
            t=t.n;
        }

        top = newTop;
    }
}