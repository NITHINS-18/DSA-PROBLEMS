class Solution {
    public int findTheWinner(int n, int k) {
        int winner=0;
        for(int i=1;i<=n;i++){
            winner=(winner+k)%i;
        }
        winner+=1;
        return winner;
    }
}