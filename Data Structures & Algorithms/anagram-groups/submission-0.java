class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
          HashMap<String, List<String>> hm= new HashMap<>();
        for(String str: strs){
            char[] word= str.toCharArray();
            Arrays.sort(word);
            String key = new String(word);

            if(!hm.containsKey(key)){
                hm.put(key, new ArrayList<>());

            }

            hm.get(key).add(str);
        }
        return  new ArrayList<>(hm.values());
    }
}
