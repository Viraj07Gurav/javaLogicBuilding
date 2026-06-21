import java.util.Scanner;

public class ReverseNo{
    public static void main(String[] args) {
        Scanner userInput=new Scanner(System.in);

        // int num=userInput.nextInt();
int num=1234;
        int rev=0;
        while (num!=0) {
                int digit=num%10;
                rev=rev*10+digit;
                num/=10;
        }
        System.out.println("reverse number is"+rev);
    }
    
}
