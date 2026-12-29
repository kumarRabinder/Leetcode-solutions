class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            int temp = num;
            int max = 0;
            int count = 0;
            while (temp > 0) {
                max = Math.max(max, temp % 10);
                count++;
                temp /= 10;
            }
            int encrypted = 0;
            while (count > 0) {
                encrypted = encrypted * 10 + max;
                count--;
            }
            sum += encrypted;
        }
        return sum;
    }
}