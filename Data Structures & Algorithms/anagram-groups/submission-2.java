class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>>map = new HashMap<>();

        for(String s: strs){
            char[] sortedArray = s.toCharArray();
            Arrays.sort(sortedArray);

            String sorted = new String(sortedArray);

            //map.putIfAbsent(key, new ArrayList<>());
            //map.get(key).add(s);
            
            if(map.containsKey(sorted)){
                map.get(sorted).add(s);
            }
            else{
                List<String> l = new ArrayList<>();
                l.add(s);
                map.put(sorted,l);
            }
        }

        return new ArrayList(map.values());

        
    }
}
