public class ReverseSentence {

    public static void main(String[] args) {
        String s = "java is easy";
        String arr[] = s.split(" ");
        String rev = " ";
        String cap = " ";
        for (int i = arr.length - 1; i >= 0; i--) {
            rev += arr[i] + " ";
        }

        for (String string : arr) {

            for (int i = string.length() - 1; i >= 0; i--) {
                rev += string.charAt(i);

            }
            rev += " ";
            // for (String word : arr) {
            //     char ch = Character.toUpperCase(word.charAt(0));
            //     String newWord = ch + word.substring(1);
            //     System.out.print(newWord + " ");
            // }

        }
        System.out.println(rev + " ");
    }
}
