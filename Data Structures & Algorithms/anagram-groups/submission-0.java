class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] arr = str.toCharArray();
            int[] count = new int[26];
            for(char c : arr){
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            map.computeIfAbsent(key, 
                k -> new ArrayList<String>()).add(str);
        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> item : map.values()){
            result.add(item);
        }
        return result;
    }
    
}
