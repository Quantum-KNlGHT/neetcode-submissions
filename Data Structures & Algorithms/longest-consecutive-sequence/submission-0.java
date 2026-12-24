class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> store = new HashSet<>();
        for(int num : nums){
            store.add(num);
        }
        int res=0;
        for(int num : nums){
            int seq = 0,  curr = num;
            while(store.contains(curr)){
                seq++;
                curr++;
            }
            res = Math.max(res, seq);
        }
        return res;
    }
}
