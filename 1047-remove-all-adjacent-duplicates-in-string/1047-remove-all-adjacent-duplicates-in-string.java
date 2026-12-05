class Solution {
    public String removeDuplicates(String s) {
        char[] res = new char[s.length()];
        int idx = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (idx > 0 && res[idx - 1] == ch) {
                idx--; // adjacent same pair cancel
            } else {
                res[idx++] = ch; // keep character
            }
        }

        return new String(res, 0, idx);
    }
}