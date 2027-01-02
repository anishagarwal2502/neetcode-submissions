class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int j = 0; j < nums.length; j++) {
            if (j > 0 && nums[j] == nums[j - 1])
                continue;
            for (int i = j + 1; i < nums.length; i++) {
                if (i > j + 1 && nums[i - 1] == nums[i])
                    continue;

                long t = (long) target - nums[i] - nums[j];
                int left = i + 1, right = nums.length - 1;

                while (left < right) {
                    if ((long) nums[left] + nums[right] == t) {
                        List<Integer> r = new ArrayList<>();
                        r.add(nums[j]);
                        r.add(nums[i]);
                        r.add(nums[left]);
                        r.add(nums[right]);
                        res.add(r);

                        left++;
                        right--;

                        while (left < right &&
                                nums[left] == nums[left - 1]) {
                            left++;
                        }

                        while (left < right &&
                                nums[right] == nums[right + 1]) {
                            right--;
                        }
                    } else if ((long) nums[left] + nums[right] < t)
                        left++;
                    else
                        right--;

                }
            }
        }
        return res;
    }
}