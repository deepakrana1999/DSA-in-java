import java.util.Queue;
import java.util.LinkedList;
public class GenerateBinaryNumber {
public String[] BinaryNumber(int n){
    String[] result=new String[n];
    Queue <String> q=new LinkedList<>();
     q.offer("1");
     for(int i=0;i<n;i++)
     {
        result[i]=q.poll();
        String n1=result[i]+"0";
        String n2=result[i]+"1";
        q.offer(n1);
        q.offer(n2);
     }
    return result;

    }    
public void print(String[] res){
    for(int i=0;i<res.length;i++){
        System.out.print(res[i]+"  ");
    }
    System.out.println();
}

 


public static void main(String[] args) {
    
    GenerateBinaryNumber b=new GenerateBinaryNumber();
    //b.BinaryNumber(10);
b.print(b.BinaryNumber(10));
}  
}
