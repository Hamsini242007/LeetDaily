class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        // char[] sChar=s.toCharArray();
        // char[] tChar=t.toCharArray();
        // Arrays.sort(sChar);
        // Arrays.sort(tChar);
        // if(Arrays.equals(sChar, tChar)) return true;
        // else return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) return false;
        }
        // for (int i = 0; i < 26; i++) {
        //     if (count[i] != 0) return false;
        // }
        return true;
    }
}