import java.util.NoSuchElementException;

public class CircularSingleLinkedlist{
    private ListNode last;
    private int length;

    private class ListNode{
        private ListNode next;
        private int data;
    
    public ListNode(int data){
        this.data=data;
    }
}
    public CircularSingleLinkedlist(){
        last=null;
        length=0;
    }
    public int length(){
        return length;
    }
    public boolean isEmpty(){
        return length==0;
    }
    public void CreateCircularLinkedList(){
        ListNode First=new ListNode(1);
        ListNode Second=new ListNode(2);
        ListNode Third=new ListNode(3);
        ListNode Fourth=new ListNode(4);
        First.next=Second;
        Second.next=Third;
        Third.next=Fourth;
        Fourth.next=First;
        last=Fourth;
    }
    public void print(){
        if(last==null){
            return ;
        }
        ListNode First=last.next;
        while(First!=last){
            System.out.print(First.data +"-->");
            First=First.next;
        }
        System.out.print(First.data+ "");
    }
    public void insertfirst(int data){
        ListNode temp=new ListNode(data);
        if(last==null){
            last=temp;
        }else{
            temp.next=last.next;
        }
        last.next=temp;
        length++;

    }
    public void insertend(int data){
        ListNode temp=new ListNode(data);
        if(last==null){
            last=temp;
            last.next=last;
        }else{
            temp.next=last.next;
            last.next=temp;
            last=temp;
        }
        length++;
    }
    public ListNode removefirst(){
        if (isEmpty()){
            throw new NoSuchElementException();
        }
        ListNode temp=last.next;
        if(last.next==last){
            last=null;
        }else{
            last.next=temp.next;
        }
        temp.next=null;
        length--;
        return temp;
    }
    public static void main(String[] args) {
        CircularSingleLinkedlist csll=new CircularSingleLinkedlist();
        csll.CreateCircularLinkedList();
       // csll.print();
        csll.insertfirst(0);
        //csll.print();
        csll.insertend(5);
       // csll.print();
       
        csll.removefirst();
        csll.print();
    }
}