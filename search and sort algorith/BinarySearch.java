public class BinarySearch {
   public int binarysearch(int []nums,int key){
    int low=0;
    int high=nums.length-1;
    while(low<=high){
        int mid=(high+low)/2;
          if(nums[mid]==key){
            return mid;
          }
          if(key<nums[mid]){
            high=mid-1;
          }
          else{
            low=mid+1;
          }
    }
    return -1 ;

   }
   public static void main(String[] args) {
    int [] nums={3,4,2,6,7,8,9};
    BinarySearch bs=new BinarySearch();
   System.out.print( bs.binarysearch(nums,8 ));

   } 
}
