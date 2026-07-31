//this question is ask in GOOGLE AMAZON ADOBE
public class spiral{
    public static void printspiral(int arr[][]){
        //firstly we will initialize the variable
        int startrow = 0;
        int startcolumn = 0;
        int endrow = arr.length-1;//this is n-1
        int endcolumn = arr[0].length-1;//this is m-1
        //here loop will start
        while(startrow <= endrow && startcolumn <= endcolumn){
            //top row where column is changing
            for(int j = startcolumn; j<=endcolumn;j++){
                System.out.print(arr[startrow][j] + " ");//here start row is constant and column value is getting printed
            }
            //right row here now row is changing so i is changing
            for(int i = startrow+1; i<= endrow; i++){
                System.out.print(arr[i][endcolumn]+" ");//here row is changing so i is varying column is constant here 
            }
            //bottom now row is constant j column is changing
            for(int j = endcolumn-1; j>= startcolumn; j--){
                if(startrow == endrow){
                    break;
                }
                System.out.print(arr[endrow][j]+" ");//here column is changing so j is varying and endrow is constant
            }
            //now left boundary is changing where column is constant and row is changing thats why i is changing
            for(int i = endrow-1 ;i>= startrow+1;i--){
                 if(startcolumn == endcolumn){
                    break;
                }
                System.out.print(arr[i][startcolumn]+ " ");
            }
            //here we update that whole value we have calculated in upwards
            startrow++;
            startcolumn++;
            endrow--;
            endcolumn--;
        } 

    }
    public static void main(String[]args){
        int arr[][] = {{1,2,3,4},
                      {5,6,7,8},
                      {9,10,11,12},
                      {13,14,15,16}};
        //here we call the function
         printspiral(arr);
    }
   
}