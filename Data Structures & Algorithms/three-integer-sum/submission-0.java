class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> processed = new HashSet<>();
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int target = -1 * nums[i], left = i + 1, right = nums.length - 1;
            if (!processed.contains(target)) {
                Set<Integer> inner = new HashSet<>();
                while (left < right) {
                    if (nums[left] + nums[right] == target) {
                        if (!inner.contains(nums[left])) {
                            List<Integer> r = new ArrayList<>();
                            r.add(nums[i]);
                            r.add(nums[left]);
                            r.add(nums[right]);
                            res.add(r);
                            inner.add(nums[left]);
                            inner.add(nums[right]);
                        }
                        left++;
                        right--;

                    } else if (nums[left] + nums[right] < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
            processed.add(target);
        }
        return res;
    }
}
