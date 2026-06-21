public class Fibonacci {
    
    public static void FibonacciCheck(int num){
        int n1=0;
        int n2=1;
        if(num>=1){
            System.out.print(n1+"\t");
        }
        if (num>2) {
            System.out.print(n2+"\t");
            
        }
        for(int i=3;i<=num;i++){
            int n3=n1+n2;
            n1=n2;
            n2=n3;

            System.out.print(n3+"\t");
        }
    }
    public static void main(String[] args) {
        FibonacciCheck(5);
    }
}
