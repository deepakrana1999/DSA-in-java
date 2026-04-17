import java.util.NoSuchElementException;

public class Queue{
    private ListNode front;
    private ListNode rear;
    private int length;
      
      private class ListNode{
          private int data;
          private ListNode next;
      public ListNode(int data){
        this.data=data;
        this.next=null;
      }    
    }
    public int length(){
        return length;
    }
    public boolean isEmpty(){
        return length==0;
    }
    public void enque(int data){
        ListNode temp=new ListNode(data);
        if(isEmpty()){
            front=temp;
        }else{
            rear.next=temp;
        }
        rear=temp;
        length++;
    }

    public int dequeue(){
        if (isEmpty()){
            throw new NoSuchElementException();
        }
        int result=front.data;
        front=front.next;
        if(front==null)
        {
       rear=null;
        }
        length--;
        return result;
        
    }

    public void print(){
        if(isEmpty()){
             return;
        }
        ListNode current=front;
        while(current!=null){
            System.out.print(current.data    +   "   ");
            current=current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        Queue queue=new Queue();
        queue.enque(10);
        queue.enque(20);
        queue.enque(30);
        queue.print();
        queue.dequeue();
        queue.print();
    }
}