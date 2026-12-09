public class DiagonalSum {
    
    public static int SumOfDiagonals(int matrix[][]){
        int sum = 0;
        
        /* // basic brute force approach O(n^^2)
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){

                if(i==j){ // primary diagonal -- top left to bottom right 
                    sum += matrix[i][j];
                }
                else if(i+j == matrix.length-1){ // secondary diagonal -- top right to bottom left 
                    sum += matrix[i][j];
                }
            }
        }
        */
       for(int i=0;i<matrix.length;i++){ // optimised approach which would result in O(n)
        //pd
        sum += matrix[i][i];
        //sd
        if(i != matrix.length-i-1)
           sum += matrix[i][matrix.length-i-1];
       }
        return sum;
    }

    public static void main(String[] args) {
        
        int[][] matrix = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                        {13,14,15,16}};
        System.out.println(SumOfDiagonals(matrix));
    }
}
