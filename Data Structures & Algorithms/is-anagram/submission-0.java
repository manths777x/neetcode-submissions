class Solution {
    public boolean isAnagram(String s, String t) {

 if (s.length() != t.length()) {return false;}

        int[] chars = new int[26];
        s= s.toLowerCase();
        t= t.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
            chars[t.charAt(i) - 'a']--;
        }

        for (int a : chars) {
            if (a != 0) {
                return false;
            }
        }
        return true;
    }

    
}
