public class CharFrequncy {
    
    public static void main(String[] args) {
        String s="banana";

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            boolean AlreadyCounted=false;

            for(int k=0;k<i;k++){
                if(s.charAt(k)==ch){
                    AlreadyCounted=true;
                    break;
                }
            }

            if(AlreadyCounted){
                continue;
            }

            int count=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)==ch){
                    count++;
                }
            }

            System.out.println(ch+"\t"+count);
        }
    }
}
