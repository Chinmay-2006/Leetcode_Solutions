class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> subs = new HashSet<>();
        int longest = 0;
        int i = 0;
        int j = 0;
        if(s == null || s.length() == 0){
            return 0;
        }
        if(s.length() == 1){
            return 1;
        }
        while(j < s.length()){
            if(!subs.contains(s.charAt(j))){
                subs.add(s.charAt(j));
                j++;
            }
            else{
                i++;
                longest = Math.max(longest, subs.size());
                subs.clear();
                j = i;
            }
        }
        longest = Math.max(longest, subs.size());
        return longest;
    }
}