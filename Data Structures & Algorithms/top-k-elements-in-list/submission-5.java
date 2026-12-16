class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] freq = new int[2002], r = new int[k];
        PriorityQueue<int[]> res = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for (int n : nums) freq[1000 + n]++;
        for (int i = 0; i < 2002; i++) {
            if (freq[i] == 0)
                continue;
            res.add(new int[] {i - 1000, freq[i]});
            if (res.size() > k)
                res.poll();
        }

        for (int i = 0; i < k; i++) r[i] = res.poll()[0];

        return r;
    }
}
