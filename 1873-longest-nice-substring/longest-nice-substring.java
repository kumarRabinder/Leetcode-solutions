class Solution {
    public String longestNiceSubstring(String s) {
        String ans = "";
        for(int i = 0; i < s.length(); i++) {
            for(int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);
                boolean nice = true;
                for(char c : sub.toCharArray()) {
                    if(Character.isLowerCase(c) &&
                       !sub.contains("" + Character.toUpperCase(c))) {
                        nice = false;
                        break;
                    }
                    if(Character.isUpperCase(c) &&
                       !sub.contains("" + Character.toLowerCase(c))) {
                        nice = false;
                        break;
                    }
                }
                if(nice && sub.length() > ans.length()) {
                    ans = sub;
                }
            }
        }
        return ans;
    }
}