class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cand1 = 0, cand2 = 0, cnt1 = 0, cnt2 = 0, v1 = 0, v2 = 0;

        for (int i : nums) {
            if (cand1 == i)
                cnt1++;
            else if (cand2 == i)
                cnt2++;
            else if (cnt1 == 0) {
                cand1 = i;
                cnt1++;
            } else if (cnt2 == 0) {
                cand2 = i;
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        for (int i : nums) {
            if (cand1 == i)
                v1++;
            if (cand2 == i)
                v2++;
        }

        List<Integer> res = new ArrayList<>();

        if (v1 > nums.length / 3)
            res.add(cand1);
        if (v2 > nums.length / 3)
            res.add(cand2);

        return res;
    }
}