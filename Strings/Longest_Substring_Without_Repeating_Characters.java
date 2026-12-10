class Solution {
    public int lengthOfLongestSubstring(String s) {  
        int max_len=0;
        int left=0;
        int right=0;
        HashSet<Character> set=new HashSet<Character>();
        while(right<s.length()) {
            char c=s.charAt(right);
            if(set.contains(c)){     
                set.remove(s.charAt(left));
                left++;
            }
            else{
                set.add(c);
                int length=right-left+1;
                max_len=Math.max(length,max_len);
                right++; 
            }
        }
        return max_len;
    }
}
