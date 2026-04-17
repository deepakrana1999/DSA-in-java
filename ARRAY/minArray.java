//find minmum value given array arr[] ={5,9,3,5,1,2}



import java.util.*;

/**
 * minArray
 */
public class minArray {

    public int find(int[] arr)
    {
        if (arr==null || arr.length==0) {
            throw new IllegalArgumentException("Invalid input") ;           
        }
        int min=arr[0];
        for (int i=0;i<arr.length ;i++) {
        if(arr[i]<min) {
            min=arr[i];    
            }
            
        }
       return min;
    }
    public static void main(String[] args) {
        int[] arr={5,9,3,5,1,2,};
        minArray ma=new minArray();
        System.out.println(ma.find(arr));       
    }
}