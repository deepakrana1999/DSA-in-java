public class BobbleSort {
    public void sort(int []arr){
        int n=arr.length;
        boolean isswaped;
        for(int i=0;i<n-1;i++){
            isswaped=false;
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    isswaped=true;
                }
            }
        if(isswaped==false){
            break;
        }
        }
    }
    public void printarray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr={6,3,2,8,9,4,};
        BobbleSort bs=new BobbleSort();
             bs.sort(arr);
             bs.printarray(arr);
    }
    }

