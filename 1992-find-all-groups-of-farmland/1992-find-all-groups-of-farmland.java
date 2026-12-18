class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        ArrayList<int[]> arr = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (land[i][j] == 1) {
                    int res[] = new int[4];
                    res[0] = i;
                    res[1] = j;
                    int a = i, b = j;
                    for (int r = i; r < rows; r++) {
                        if (land[r][j] == 0) {
                            break;
                        }
                        for (int c = j; c < cols; c++) {
                            if (land[r][c] == 0) {
                                break;
                            }
                            a = r;
                            b = c;
                            land[r][c] = 0;
                        }
                    }
                    res[2] = a;
                    res[3] = b;
                    arr.add(res);
                }
            }
        }
        return arr.toArray(new int[arr.size()][]);
    }
}