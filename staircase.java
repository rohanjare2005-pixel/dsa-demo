public class staircase {
    public static boolean staircasesearch(int arr[][] , int key){
        int row = 0, col = arr[0].length-1;//here we set starting point
        while(row < arr.length && col >= 0){//this is end of searching loop where{row<arr.length} this from row from 0 reach to final row by searching ; {col >= 0)} and from final column arr[0].length-1 we reched first column by this searching
                if(arr[row][col] == key){
                    System.out.println("key found" + "(" + row + "," +col +")");
                    return true;
                }
                //here we wil search from top right corner that is 40 element
                else if(key < arr[row][col]){
                    col--;//this tells that column goes --  that is it goes to left
                }
                else{//this else tells that key > cell value so move downwords
                    row++;//this tells that row get ++ that is row get at bottom
                }

        }
        //while checking whole loop if there still we do not get an key then
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args){
        int arr[][] = {{10,20,30,40},
                       {15,25,35,45},
                       {27,29,37,48},
                       {32,33,39,40}};
        int key = 33;
        staircasesearch(arr,key);
    }
    
}
