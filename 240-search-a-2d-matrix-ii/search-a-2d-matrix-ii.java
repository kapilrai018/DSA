class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalrow =matrix.length;
        int totalcolumn= matrix[0].length;

        int row=0;
        int column=totalcolumn - 1;

        while(row < totalrow  && column >= 0) {

            if(matrix[row][column] == target){
                return true;
            }
            if(matrix[row][column] < target){
                row++;
            }
            else{
                column--;
            }
        }
        return false;
    }
}