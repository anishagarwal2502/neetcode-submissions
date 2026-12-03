class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long l = 1, r = 0, ans = 0;

        for (int p : piles) r = Math.max(r, p);

        while (l <= r) {
            long mid = l + (r - l) / 2;
            long hours = hoursToEatMidPerHour(piles, mid);

            if (hours <= h) {
                ans = mid;
                r = mid - 1;
            } else
                l = mid + 1;

            // System.out.println(mid + " " + hours + " " + ans);
        }

        return (int) ans;
    }

    long hoursToEatMidPerHour(int[] piles, long mid) {
        long h = 0;
        for (int p : piles) h += Math.ceil((double) p / mid);
        return h;
    }
}
