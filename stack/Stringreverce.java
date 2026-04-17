import java.util.Stack;
public class Stringreverce {
    public static String reverce(String str){
        Stack<Character> stack=new Stack<>();
        char[] chars=str.toCharArray();
        for(char c:chars){
            stack.push(c);
        }
        for(int i=0;i<str.length();i++){
           chars[i]= stack.pop();
        }
        return new String(chars);
    }
    public static void main(String[] args) {
        String str="DEEPAK";
        System.out.println("befer reverce--"+ str);
        System.out.println("after reverce--"+ reverce(str));
    }
    
}
