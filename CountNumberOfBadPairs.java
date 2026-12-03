import java.util.*;

class CountNumberOfBadPairs {
    public long countBadPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        long good = 0;
        long n = nums.length;

        for (int i = 0; i < n; i++) {
            int key = nums[i] - i;

            good += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        long total = n * (n - 1) / 2;

        return total - good;
    }
}