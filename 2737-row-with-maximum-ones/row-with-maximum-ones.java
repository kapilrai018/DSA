
class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {

        int max = -1;
        int ansrow = 0;

        for (int i = 0; i < mat.length; i++) {

            int count = 0;

            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == 1) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                ansrow = i;
            }
        }

        return new int[]{ansrow, max};
    }
}
