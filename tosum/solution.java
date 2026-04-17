
import java.util.HashMap;
import java.util.Map;

class solution{
    public int[] tosum (int[]nums,int target){
        int[]result=new int[2];
       Map<Integer,Integer> Map=new HashMap<Integer,Integer>();
       for(int i=0;i<nums.length;i++){
        if (Map.containsKey(target-nums[i])){
            result[1] = i;
            result[0] = Map.get(target - nums[i]);
            return result;
        }
        Map.put(nums[i], i);
    }
    return result;
}
        
       
    
 public static void name(String[]args) {
solution sul=new solution();
int[] nums={2,3,4,6};
System.out.println(sul.tosum(nums, 5));
 }}