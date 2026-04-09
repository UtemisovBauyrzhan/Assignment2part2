class HeapifyTask {

    public static void main(String[] args){
        int[] a = {3,5,1,2};

        heapify(a, a.length, 0);

        for(int i:a) System.out.print(i+" ");  // ✅ OUTPUT
    }

    static void heapify(int[] a, int n, int i){
        int largest = i;
        int l = 2*i+1;
        int r = 2*i+2;

        if(l<n && a[l]>a[largest]) largest=l;
        if(r<n && a[r]>a[largest]) largest=r;

        if(largest!=i){
            int t=a[i]; a[i]=a[largest]; a[largest]=t;
            heapify(a,n,largest);
        }
    }
}