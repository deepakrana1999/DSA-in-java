public class LineorSearch{
    public int search(int [] arr,int n,int x){
       for(int i=0;i<n;i++){
        if(arr[i]==x){
            return i ;
        }
       }
       return -1;
    }
    public static void main(String[] args) {
        int [] arr={5,6,2,7,8,4,9};
        LineorSearch ls=new LineorSearch();
        
        System.out.print(ls.search(arr,arr.length, 7));
    }
}