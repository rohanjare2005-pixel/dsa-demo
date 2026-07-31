public class diagonal{
    public static int diagonalsum(int matrix[][]){
      int sum = 0;
      //loop 
      for(int i = 0 ; i<matrix.length; i++){
        //here we calculated primary diagonal
        sum+= matrix[i][i];
        //here for odd matrix if same element add here then
        if(i != matrix.length-1-i){//we know that i is not eual to sencondary matrix 
            //in this condition j= n-i-1
            //and here that middile element will not consider
    
        sum+= matrix[i][matrix.length-i-1];//here seconary diagonal is calculated
        }
      }
      return sum;
    }
    public static void main(String[] args){
        int matrix[][] = {{1,2,3,4},
                         {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
        //here we call the function
         System.out.println("Diagonal Sum = " + diagonalsum(matrix));
    
    }
}