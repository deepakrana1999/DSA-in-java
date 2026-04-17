public class Arrayutil{
   public void Arrayprint(int[] arr){
      int n=arr.length;
	  for(int i=0;i<n;i++){
	    System.out.print(arr[i]+" ");
				
	  }
      System.out.println();
	  
	  }

 public void arrayDemo(){
   int[] myarray=new int[5];
   myarray[0]=5;
   myarray[1]=1;
   myarray[2]=8;
   myarray[3]=2;
   myarray[4]=9;
   myarray[2]=10;
    Arrayprint(myarray); 
   }
   
      public static void main(String[] args){
	    Arrayutil arrayutil=new Arrayutil();
		arrayutil.arrayDemo();
		
		}
		}