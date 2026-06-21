public class ReverseString {
    
    public static void Reverse(String str){
        String s=str;
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev+=s.charAt(i);
        }
        System.out.println(rev);
        if(s.equals(rev)){
            System.out.println("palindrome");

        }
        else{
            System.out.println(" not palindrome");
        }

    }

    public static void main(String[] args) {
        Reverse("hello");
   }
}
