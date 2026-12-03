class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = 0, ans = 0;

        for (int p : piles) r = Math.max(r, p);

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (hoursToEatMidPerHour(piles, mid) <= h) {
                ans = mid;
                r = mid - 1;
            } else
                l = mid + 1;
        }

        return ans;
    }

    int hoursToEatMidPerHour(int[] piles, int mid) {
        int h = 0;
        for (int p : piles) h += Math.ceil((double) p / mid);
        return h;
    }
}
