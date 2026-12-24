class Solution {
    public boolean isAnagram(String s, String t) {
        char c[] = s.toCharArray();
        char c1[] = t.toCharArray();

        Arrays.sort(c);
        Arrays.sort(c1);
        if(Arrays.equals(c,c1))
            return true;
        else
            return false;


    }
}
