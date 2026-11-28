import java.util.*;
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
      int n = items.length;
        int max = n;

        int[] freq = new int[max + 1];

        
        for (int[] item : items) {
            freq[item[0]]++;
        }

        
        for (int i = 1; i <= max; i++) {
            for (int j = i * 2; j <= max; j += i) {
                freq[i] += freq[j];
            }
        }

        
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        int minPrice = items[0][1];
        long ans = 0;
        long remaining = budget;

       
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            int freeCount = freq[factor] - 1;

            long take = Math.min(freeCount, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        
        ans += remaining / minPrice;

        return (int) ans;   
    }
}