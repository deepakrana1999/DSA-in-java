public class InsertionSort {
    public void insertionsort(int[] arr){
       int n=arr.length;
       for(int i=1;i<n;i++){
             int temp=arr[i];
             int j=i-1;
             while(j>=0 && arr[j]>temp){
                arr[j+1]=arr[j];
                j=j-1;
             }
             arr[j+1]=temp;
       }  
    }
  public void   printarray(int[] arr){
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+"  ");
    }
    System.out.println();
  }
    
    public static void main(String[] args) {
        int [] array={9,7,8,6,4,5,3};
        InsertionSort ins=new InsertionSort();
        ins.insertionsort(array);
        ins.printarray(array);
    }
}
