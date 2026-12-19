class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        int start = 0;
        int end = cols - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int maxRow = 0;

            for(int i = 0; i < rows; i++) {
                if(mat[i][mid] > mat[maxRow][mid]) {
                    maxRow = i;
                }
            }

            int left = (mid > 0) ? mat[maxRow][mid - 1] : -1;
            int right = (mid < cols - 1) ? mat[maxRow][mid + 1] : -1;

            int current = mat[maxRow][mid];

            if(current > left && current > right) {
                return new int[] {maxRow, mid};
            } else if(right > current) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return new int[]{-1,-1};
    }
}