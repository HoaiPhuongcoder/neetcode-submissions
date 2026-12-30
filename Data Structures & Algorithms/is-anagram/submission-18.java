class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arrS = s.toCharArray();
        int [] rs = new int[26];
        for(char item : arrS){
            rs[item - 'a']++;
        }

        char[] arrT = t.toCharArray();
        int [] rt = new int[26];
        for(char item : arrT){
            rt[item - 'a']++;
        }
        return Arrays.equals(rs, rt);
    }
}
