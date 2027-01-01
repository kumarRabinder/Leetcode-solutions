class Solution {
    public long smallestNumber(long num) {
        if(num == 0) return 0;
        boolean neg = num < 0;
        char[] arr = String.valueOf(Math.abs(num)).toCharArray();
        Arrays.sort(arr);
        if(neg) {
            String s = new StringBuilder(new String(arr)).reverse().toString();
            return -Long.parseLong(s);
        }
        if(arr[0] == '0') {
            int i = 0;
            while(arr[i] == '0') {
               i++;
            }
            char temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
        }
        return Long.parseLong(new String(arr));
    }
}