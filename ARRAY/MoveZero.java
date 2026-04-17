import javax.print.attribute.standard.RequestingUserName;

public class MoveZero {


    public void printarray(int []arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }System.out.println();
    }
    public void demo(){
        int[] arr={8,1,0,2,1,0,3};
        printarray(arr);
         movezero(arr,arr.length);
        printarray(arr);

    }

    public void movezero(int arr[],int n){
        int j=0;
        for(int i=0;i<n;i++){
            if (arr[i]!=0 && j==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            if (arr[j]!=0){
                  j++;
            }
        }

    }

    public static void main(String[] args){
        MoveZero M =new MoveZero();
          M.demo();
    }
    
}
