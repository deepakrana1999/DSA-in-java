//Given an array of integer ,return an arrray  with even integer remove 
//in put:{3,2,4,7,10,6,5}
//out put:{3,7,5}

public class RemoveEvenInt{
   public static void  Arrayprint(int[] arr){
      int n=arr.length;
	  for(int i=0;i<n;i++){
	    System.out.print(arr[i]+" ");
				
	  }
      System.out.println();
	  
	  }

 public static int[] removeeven(int[] arr){
	 int oddcount=0;
	 for(int i=0;i<arr.length;i++){
		 if (arr[i]% 2 !=0){
		 oddcount++;
		 }
	 }
   int[] result=new int[oddcount];
     int idx =0;
	 for(int i=0;i<arr.length;i++){
		 if(arr[i]%2 !=0){
			 result[idx]=arr[i];
			 idx++;
		 }
	 }
	 return result;
 }
   
      public static void main(String[] args){
	    int[] arr={3,2,4,7,10,6,5};
	Arrayprint(arr);
	int [] Result=removeeven(arr);

	Arrayprint(Result);
		}
		}