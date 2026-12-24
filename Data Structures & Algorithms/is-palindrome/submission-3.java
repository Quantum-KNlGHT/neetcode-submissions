class Solution {
    public boolean isPalindrome(String s) {

        char s1[] = s.toLowerCase().replaceAll("[^a-z0-9]","").toCharArray();

        for(int i=0; i<s1.length/2; i++){
            if(s1[i]!=s1[s1.length-1-i])
                return false;
        }
        return true;
    }
}
