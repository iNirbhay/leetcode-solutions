
class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {

        int[][] result = new int[rows * cols][2];
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};

        int r = rStart;
        int c = cStart;

        int index = 0;
        int dir = 0;
        int steps = 1;

        result[index++] = new int[]{r, c};

        while (index < rows * cols) {
            for (int repeat = 0; repeat < 2; repeat++) {
                for (int i = 0; i < steps; i++) {
                    r += dr[dir];
                    c += dc[dir];
                    if (r >= 0 && r < rows &&
                        c >= 0 && c < cols) {
                        result[index++] = new int[]{r, c};
                    }
                }
                dir = (dir + 1) % 4;
            }
            steps++;
        }

        return result;
    }
}
