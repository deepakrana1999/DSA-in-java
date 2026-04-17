import java.util.List;

import javax.swing.text.Position;

public class SinglyLinkedLIst{
    private ListNode head;
    private static class ListNode{
        private int data;
        private ListNode next;

        public ListNode(int data){
            this.data=data;
            this.next=null;
        }
    }
    public void display(){
        ListNode current =head;
        while(current!=null){
            System.out.print(current.data +" --> ");
            current=current.next;
        }
        System.out.println("null");
    }
    public int length(){
        if (head==null){
            return 0;
        }
           int count=0;
          ListNode current=head;
          while (current!=null){
            count++;
            current=current.next;
          }return count;

    }
    public void insertfirst(int value){
        ListNode newnode=new ListNode(value);
          newnode.next=head;
          head=newnode;
    }
    public void insertlast(int value){
        ListNode newnode=new ListNode(value);
        if(head==null){
            head=newnode;
            return;
        }
        ListNode current=head;
        while(current.next!=null){
            current=current.next;
        }current.next=newnode;
    }
    public void insert(int position,int value){
         ListNode node=new ListNode(value);
         if (position==1){
            node.next=head;
            head=node;
         }else{
            ListNode previous=head;
            int count=1;//position-1
            while(count<position-1){
                previous=previous.next;
                count++;
            }
            ListNode current=previous.next;
            previous.next=node;
            node.next=current;
         }
        
    }
    public ListNode deletefirst(){
        if(head==null){
            return null;
        }
        ListNode temp =head;
        head=head.next;
        temp.next=null;
        return temp;
    }
    public ListNode deletelast(){
        if (head==null||head.next==null){
            return head;
        }
        ListNode current=head;
        ListNode previous=null;
        while(current.next!=null){
            previous=current;
            current=current.next;
        }
        previous.next=null;
        return current;
    }
    public void delete(int position){
        if(position==1){
            head=head.next;
        }else{
            ListNode previous=head;
            int count=1;
            while(count<position-1){
                previous=previous.next;
                count++;
            }
            ListNode current=previous.next;
            previous.next=current.next;
        }
    }
    public static void main(String [] args){
        SinglyLinkedLIst sll=new SinglyLinkedLIst();
        sll.head=new ListNode(10);
        ListNode second=new ListNode(1);
        ListNode third=new ListNode(8);
        ListNode fourth=new ListNode(11);

        sll.head.next=second;
        second.next=third;
        third.next=fourth;
        sll.display();
        System.out.println("length is= "+ sll.length());
        sll.insertfirst(10);
        sll.display();
        sll.insertlast(13);
        sll.display();
        sll.insert(3, 15);
        sll.display();
        System.out.println(sll.deletefirst().data);
        sll.display();
        System.out.println(sll.deletelast().data);
        sll.display();
        sll.delete(2);
        sll.display();
        
    }
}