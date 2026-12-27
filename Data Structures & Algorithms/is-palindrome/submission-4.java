class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toLowerCase().replaceAll("[^0-9a-z]","").toCharArray();
        for(int i=0; i<arr.length/2; i++){
            if(arr[i]!=arr[arr.length-1-i])
                return false;
        }
        return true;
        
    }
}
