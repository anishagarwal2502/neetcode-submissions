class Solution {
    public void sortColors(int[] nums) {
        int z = 0, o = 0, n = nums.length, t = n - 1, current = 0;

        while (current <= t) {
            if (nums[current] == 0) {
                swap(nums, current, z);
                z++;
                current++;
            } else if (nums[current] == 2) {
                swap(nums, current, t);
                t--;
            } else {
                current++;
            }
        }
    }

    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}