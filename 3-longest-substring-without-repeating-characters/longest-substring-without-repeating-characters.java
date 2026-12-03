class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashMap<Character,Integer>map=new HashMap<>();
       int n=s.length();
       int l=0;
       int r;
       int c=0;
       for(r=0;r<n;r++){
         if(map.containsKey(s.charAt(r))){
            int val=map.get(s.charAt(r));
             l=Math.max(l,val+1);
         }
         map.put(s.charAt(r),r);
         c=Math.max(c,r-l+1);
       }
       return c;
    }
}