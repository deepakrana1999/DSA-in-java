import java.net.SocketPermission;

public class DoubleLinkedList{
    private ListNode head;
    private ListNode tail;
    private int length;

      private static class ListNode{
        private int data;
        private ListNode next;
        private ListNode previous;

        public ListNode(int data){
            this.data=data;
        }

    }
        public DoubleLinkedList(){
            this.head=null;
            this.tail=null;
            this.length=0;
        } 

        public boolean isEmpty(){
            return length==0;
        }

        public int length(){
            return length;
        }  
         
        public void displayforward(){
            if (head==null){
                return;
            }
            ListNode temp=head;
            while(temp!=null){
                System.out.print(temp.data +" --> ");
                temp=temp.next;
                   }
                   System.out.println("null");
        }

        public void displaybackword(){
            if(tail==null){
                return;
            }
            ListNode temp=tail;
            while(temp!=null){
                System.out.print(temp.data+" --> ");
                temp=temp.previous;
            }
            System.out.print("null");
        }
        public static void main(String[] args) {
            DoubleLinkedList dll=new DoubleLinkedList();
            dll.head=new ListNode(10);
            dll.tail=new ListNode(50);
            ListNode secound=new ListNode(20);
            ListNode thired=new ListNode(30);
            ListNode fourth=new ListNode(40);
                  

                   dll.head.next=secound;
                   secound.previous=dll.head;
                   secound.next=thired;
                   thired.previous=secound;
                   thired.next=fourth;
                   fourth.previous=thired;
                   fourth.next=dll.tail;
                   dll.tail.previous=fourth;
                  // fourth.next=dll.tail;

                   //dll.tail.previous=fourth;
                   //fourth.previous=thired;
                   //thired.previous=secound;
                   //secound.previous=dll.head;

                   dll.displayforward();
                   dll.displaybackword();

        } 
    }

