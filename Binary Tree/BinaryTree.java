import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class BinaryTree{
    private  TreeNode root;
    private class TreeNode{
        private TreeNode left;
        private TreeNode right;
        private int data;
           public TreeNode(int data){
            this.data=data;
           }
    }


//preeorder traversal useing recurtion
    public void RPreorder(TreeNode root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
         RPreorder(root.left);
         RPreorder(root.right);
         
    }

//preorder traversal using itaration
    public void IPreorder(TreeNode root){
        if (root==null){
            return;
        }
        Stack<TreeNode> stack=new Stack<>();
        stack.push(root);
           while(!stack.isEmpty()){
                 TreeNode temp=stack.pop();
                 System.out.print(temp.data+" ");
                   if (temp.right!=null){
                    stack.push(temp.right);
                   }
                   if (temp.left!=null){
                    stack.push(temp.left);
                   }
                
           }
}   

//in-order tavaersal using recursion
public void RInorder(TreeNode root){
    if (root==null){
        return;
    }
  RInorder(root.left);
  System.out.print(root.data +" ");
  RInorder(root.right);
}


//in-order traversal using Itaration
public void IInorder(TreeNode root){
    if(root==null){
        return;
    }
    Stack<TreeNode> stack=new Stack<>();
    TreeNode temp=root;
    while(!stack.isEmpty()||temp!=null){
        if(temp!=null){
            stack.push(temp);
            temp=temp.left;
        }else{
            temp=stack.pop();
            System.out.print(temp.data+" ");
            temp=temp.right;
        }
}  
} 

//post-order traversal using iteration
  public void Ipostorder (TreeNode root){
    TreeNode current=root;
    Stack<TreeNode> stack=new Stack<>();
    while(current!=null||!stack.isEmpty()){
        if(current!=null){
            stack.push(current);
            current=current.left;
        }
        else{
            TreeNode temp=stack.peek().right;
            if(temp==null){
                temp=stack.pop();
                System.out.print(temp.data+" ");
                while(!stack.isEmpty() && temp==stack.peek().right){
                    temp=stack.pop();
                    System.out.print(temp.data+" ");
                }
            }
            else{
                current=temp;
            }
        }
    }

  }


  //postorder traversal using recursion

  public void RPostorder(TreeNode root){
    if(root==null){
        return;
    }
    RPostorder(root.left);
    RPostorder(root.right);
    System.out.print(root.data+" ");
  }

//level order traversal
public void Levelorder(TreeNode root){
if(root==null){
    return;
}
Queue<TreeNode> queue=new LinkedList<>();
queue.offer(root);
while(!queue.isEmpty()){
    TreeNode temp=queue.poll();
    System.out.print(temp.data +" ");

if(temp.left!=null){
    queue.offer(temp.left);
}
if(temp.right!=null){
    queue.offer(temp.right);
}
} 
}

//find maximum value in binary tree
public int findmax(TreeNode root){
    if(root==null){
        return Integer.MIN_VALUE;
    }
    int result=root.data;
    int left=findmax(root.left);
    int right=findmax(root.right);
    if(left>result){
        result=left;
        if(right>result){
            result=right;
            
        }
    }return result;
}

    public void CreatBinaryTree(){
        TreeNode first=new TreeNode(1);
         TreeNode second=new TreeNode(2);
         TreeNode third=new TreeNode(3);
         TreeNode fourth=new TreeNode(4);
         TreeNode fifth=new TreeNode(5);


         root=first;
         first.left=second;
         first.right=third;
         second.left=fourth;
         second.right=fifth;
         System.out.println("preorder traversal");
         RPreorder(root);
         System.out.println();
         IPreorder(root);
         System.out.println();
         System.out.println("Inorder taversal");
         RInorder(root);
         System.out.println();
         IInorder(root);
         System.out.println();
         System.out.println("postorder traversal");
         Ipostorder(root);
         System.out.println();
         RPostorder(root);
         System.out.println();
         System.out.println("level order");
         Levelorder(root);
         System.out.println();
        System.out.print( findmax(root));
    }
    public static void main(String[] args) {
        BinaryTree B=new BinaryTree();
        B.CreatBinaryTree();
       //B.Ipostorder()
       
    }
}