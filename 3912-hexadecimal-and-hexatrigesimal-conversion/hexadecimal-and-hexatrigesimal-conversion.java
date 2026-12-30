class Solution {
    public String concatHex36(int n) {
        String hex = convert(n * n, 16);
        String base36 = convert(n * n * n, 36);
        return hex + base36;
    }
    public String convert(int num, int base) {
        String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int rem = num % base;
            sb.append(digits.charAt(rem));
            num /= base;
        }
        return sb.reverse().toString();
    }
}