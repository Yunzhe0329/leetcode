package lc1992_Find_All_Groups_of_Farmland;

// LeetCode 1992. Find All Groups of Farmland
// 0 represent a hectare of forested land (0 代表一公頃的林地)
// 1 represent a hectare of farmland (1 代表一公頃的農地)
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0
                        || (i > 0 && land[i - 1][j] == 1)
                        || (j > 0 && land[i][j - 1] == 1)) {
                    continue;
                }
                int r = i, c = j;
                while (r + 1 < m && land[r + 1][c] == 1) r++;
                while (c + 1 < n && land[r][c + 1] == 1) c++;
                result.add(new int[] {i, j, r, c});
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
