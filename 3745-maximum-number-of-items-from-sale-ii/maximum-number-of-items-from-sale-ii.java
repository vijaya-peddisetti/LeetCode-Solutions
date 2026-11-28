import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] count = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            count[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        for (int i = 1; i <= n; i++) {
            for (int j = i * 2; j <= n; j += i) {
                count[i] += count[j];
            }
        }

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = count[items[i][0]] - 1;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int ans = 0;

        for (int[] item : arr) {
            int price = item[0];
            int free = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            int buy = Math.min(budget / price, free);

            ans += buy * 2;
            budget -= buy * price;
        }

        ans += budget / minPrice;

        return ans;
    }
}