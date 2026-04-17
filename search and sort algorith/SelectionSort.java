public class SelectionSort {
   public void sort(int[] arr){
       int n=arr.length;
       for(int i = 0;i<n-1;i++){
        int min=i;
        for(int j=i+1;j<n;j++){
            if(arr[j]<arr[min]){
                min=j;
            }
        }
        int temp=arr[min];
          arr[min]=arr[i];
          arr[i]=temp;
       }
   } 
   public void printarray(int []arr){
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+"  ");

    }System.out.println();
   }
   public static void main(String[] args) {
    int[] array={6,7,0,8,9,4,3,5};
    SelectionSort sls=new SelectionSort();
    sls.sort(array);
    sls.printarray(array);
   }
}
