
import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {

        int n = score.length;

        int[] arr = score.clone();
        Arrays.sort(arr);

        String[] result = new String[n];

        for (int i = 0; i < n; i++) {

            int rank = 0;

            for (int j = 0; j < n; j++) {
                if (score[i] == arr[j]) {
                    rank = n - j;
                    break;
                }
            }

            if (rank == 1) {
                result[i] = "Gold Medal";
            }
            else if (rank == 2) {
                result[i] = "Silver Medal";
            }
            else if (rank == 3) {
                result[i] = "Bronze Medal";
            }
            else {
                result[i] = String.valueOf(rank);
            }
        }

        return result;
    }
}
