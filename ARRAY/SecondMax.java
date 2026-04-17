public class SecondMax {
    int findsecond_max(int[] arr)
    {
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length ;i++)
        {
            if(arr[i]>max){
            secondmax=max;
            max=arr[i];
        }else if (arr[i]>secondmax && arr[i]!=max){
            secondmax= arr[i];
        }
        
    } return  secondmax; 

}
public static void  main(String[] args) {
    int [] arr={5,3,8,2,9,6};
    SecondMax smax=new SecondMax();
    int S = smax.findsecond_max(arr);
    System.out.println("second max="+ S);

}
    
}
