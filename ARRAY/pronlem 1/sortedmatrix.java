//Given a row and column wise(n*n) sorted matrix writen aprogram 
//to search a key in agiven matrix
 //         0     1    2    3

 //   0     10    20   30   40

 //   1     15    25   35   45

 //   2     27    29   37   48

 //   3     32    33   39   51

//      matrix[4][4]

//    search(matrix,4,32)
public class sortedmatrix{
    public void search(int[][]matrix,int n,int x){
        int i=0;
        int j=n-1;
        while(i<n && j>=0){
            if(matrix[i][j]==x){
                System.out.println("x found at--"+" " +i+" , "+j);
                return;
            }
            if(matrix[i][j]> x){
                j--;
            }else{
                i++;
            }
        }
        System.out.println("value not found");
    }
    public static void main(String[] args) {
        int matrix[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,51}};
        sortedmatrix sm=new sortedmatrix();
        sm.search(matrix,4,32);
    }
}