class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>> map = new HashMap<>();

        for(String s: strs){
            char[] sortedArray = s.toCharArray();
            Arrays.sort(sortedArray);
            String sortedString = new String(sortedArray);
            if(map.containsKey(sortedString)){
                map.get(sortedString).add(s);
            }else{
                List<String> l = new ArrayList<>();
                l.add(s);
                map.put(sortedString, l);
            }

        }
        return new ArrayList<>(map.values());
        
    }
}
