class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length-1;
        int sum = 0;
        int res[] = new int[2];
        while(left<right){
            sum = numbers[left]+numbers[right];
            if(sum!=target && sum >target)
                right--;
            else if(sum!=target && sum<target)
                left++;
            else{
                return new int[]{left+1,right+1};
            }
        }
        return res;
    }
}
