

public class BinarySearchTree{
    private TreeNode root;
    private class TreeNode{
       private int data;
       private TreeNode left;
       private TreeNode right;
           public TreeNode(int data){
            this.data=data;
           }

    }
    //print value in bst in inorder form
    public void inorder(){
        inorder(root);
    }
      public void inorder(TreeNode root){
        if(root==null){//base case
             return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
      } 

//insert a value in bst
    public void insert(int value){
        root= insert(root,value);
    
    }
    public TreeNode insert(TreeNode root,int value){
        if (root==null){ //base case
            root=new TreeNode(value);
            return root;
        }
        if(value<root.data){
        root.left=insert(root.left, value);
    }else{
        root.right=insert(root.right, value);
    }
    return root;

 }
//search a value in bst tree
public TreeNode search(int key){
return search(root, key);
}
public TreeNode search(TreeNode root,int key){
    if(root==null||root.data==key){
       return root;
    }
if(key<root.data){
    return search(root.left, key);
}else{
    return search(root.right, key);
}

}
//bst is  valid or not
public boolean isvalid(long min,long max){
     return isvalid( root,min, max);
}
public boolean isvalid(TreeNode root,long min,long max){
if(root==null){
    return true;
}
if(root.data<=min||root.data>=max){
    return false;
}
boolean left=isvalid(root.left, min, root.data);
if(left){
    boolean right=isvalid(root.right, root.data, max);
    return right;
}
return false;
}

 public void print(){
    insert(10);
    insert(7);
    insert(12);
    insert(5);
    insert(3);
    insert(11);
    insert(15);
    
    
 }
 public static void main(String[] args) {
    BinarySearchTree bst=new BinarySearchTree();
    bst.print();
    bst.inorder();

System.out.println();
if(bst.search(11)!=null){
    System.out.println("key is found  !!!");
}else{
    System.out.println("key is not found!!!!");
}
System.out.println();


if(bst.isvalid(Long.MAX_VALUE,Long.MAX_VALUE)){
    System.out.println("bst is valid!!!");
}else{
    System.out.println("bst is not valid!!!");
}
 }
}