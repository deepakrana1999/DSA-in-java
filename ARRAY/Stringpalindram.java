public class Stringpalindram {
    public boolean ispalindram(String word){
        char[] charArray =word.toCharArray();//convert string to char Array
        int start=0;
        int end =word.length()-1 ;
        while(start<end){
            if (charArray[start]!=charArray[end]){
                return false;
            }
            start++;
            end--;
        } return true;
    }
    public static void main(String[]args){
        Stringpalindram palindram = new Stringpalindram();
          if (palindram.ispalindram("madam")){
            System.out.println("the string is palindram !!");
          } 
          else{
            System.out.println("the string is not palindram!!");
          }

    }
}
