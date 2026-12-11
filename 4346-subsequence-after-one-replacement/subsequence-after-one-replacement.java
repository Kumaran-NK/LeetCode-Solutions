class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }
        int replaced = 0;
        int notReplaced = 0;
        int index = 0;
        boolean isUsed = false;
        while (index < t.length()&&replaced<s.length()&&notReplaced<s.length()) {
            if (t.charAt(index) == s.charAt(replaced) || !isUsed) {
                replaced++;
            }
            if (t.charAt(index) == s.charAt(notReplaced)) {
                notReplaced++;
            }
            isUsed = replaced != notReplaced;
            index++;
        }

        return replaced==s.length()||notReplaced==s.length();

    }
}