class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalrow = matrix.length;
        int totalcolumn = matrix[0].length;
        int st= 0;
        int n = totalrow * totalcolumn;
        int end = n - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;
            int rowindex =mid / totalcolumn;
            int columnindex=mid % totalcolumn;

            if (matrix[rowindex][columnindex] == target ) {
                return true;
            } else if ( matrix[rowindex][columnindex] < target) {
                st = mid + 1;
            } else {
                 end= mid - 1;
            }
        }

        return false;
    }
}