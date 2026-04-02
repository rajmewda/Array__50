public class Plaindrome {

     public static void main(String[] args) {
        String s="raj jar";
        int start=0;
        int end=s.length()-1;
        Boolean result=true;
        while (start<end) {
 while(start < s.length() && !Character.isLetterOrDigit(s.charAt(start))){
    start++;
}
while(end < s.length() && !Character.isLetterOrDigit(s.charAt(end))){
    end--;
}
            if(Character.toLowerCase(s.charAt(start))!=Character.toLowerCase(s.charAt(end))){
                result=false;
                break;

            }
            start++;
            end--;
           
            
        }
       System.out.println(result);
     }
}