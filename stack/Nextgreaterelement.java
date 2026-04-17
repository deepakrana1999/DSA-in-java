import java.util.Stack;
public class Nextgreaterelement {
    int[] nextgreaterelement(int[]arr){
        int len=arr.length;
        int[] result=new int[len];
        Stack<Integer> stack=new Stack<>();
        for(int i=len-1;i>=0;i--){
            if (!stack.isEmpty()){
                  while(!stack.isEmpty() && stack.peek()<=arr[i]){
                    stack.pop();
                  }

            }
            if(stack.isEmpty()){
                result[i]=-1;
            }else{
                result[i]=stack.peek();
            }
         stack.push(arr[i]);   
        }return result;
    }
    public void print(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Nextgreaterelement n=new Nextgreaterelement();
        int[] array={4,7,3,4,8,1};
       n.print(array);
       // int[]greater=new int [array.length];
      //  greater=n.nextgreaterelement(array);
      //  System.out.println("nextgreater element is--"+ greater);
         n.print(n.nextgreaterelement(array));
    }
}
