class Solution {
    public int getSum(int a, int b) {
        int res = 0, carry = 0;

        for (int i = 0; i < 32; i++) {
            int ai = (a >> i) & 1, bi = (b >> i) & 1, count1 = 0;
            if (ai == 1)
                count1++;
            if (carry == 1)
                count1++;
            if (bi == 1)
                count1++;

            if (count1 == 1) {
                carry = 0;
                res |= 1 << i;
            } else if (count1 == 2) {
                carry = 1;
            } else if (count1 == 3) {
                carry = 1;
                res |= 1 << i;
            } else
                carry = 0;
        }

        return res;
    }
}
