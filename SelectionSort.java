public class SelectionSort {
    
    public static void main(String[] args) {
        int a[]={20,10,5,2,12};
        int min_idx=0;
        for(int i=0;i<a.length;i++){

            for(int j=i+1;j<a.length;j++){

                if(a[j]<a[min_idx]){
                    min_idx=j;
                }
            }

            int temp=a[i];
            a[i]=a[min_idx];
            a[min_idx]=temp;


            for (int j : a) {
                System.out.print(j+"\t");
                
            }
              System.out.println();

        }

    }
}
