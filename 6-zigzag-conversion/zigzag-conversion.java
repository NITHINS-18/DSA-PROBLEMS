class Solution {
    public String convert(String s, int numRows) {
     if(numRows==1 || s.length()<=numRows){
            return s;
        }
        String k = "";
        int n=s.length();
        int z=2*(numRows-1);
        for(int i=0;i<numRows;i++){
            for(int j=i;j<n;j+=z){
                k+=s.charAt(j);
                int next=j+z-2*i;
                if(i>0 && i<numRows-1 && next<n){
                    k+=s.charAt(next);
                }
            }
        }
        return k.toString();
    }
}