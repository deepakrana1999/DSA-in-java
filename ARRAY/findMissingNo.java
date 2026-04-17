import java.util.*;
public class findMissingNo {
    public static int findmissingnumber(int[] arr){
        int n=arr.length+1;
        int sum=n*(n+1)/2;
        for(int num:arr){
              sum=sum-num;
        }return sum;
    }
    public void arrayDemo(){
        int []arr={1,3,6,8,2,4,7,};
        System.out.println(findmissingnumber(arr));
    }
    public static void main(String[]args){
        findMissingNo miss=new findMissingNo();
        miss.arrayDemo();
    }
    
}
