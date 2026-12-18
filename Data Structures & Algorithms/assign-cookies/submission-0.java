class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int count=0;
        
        int n= g.length;
        int m= s.length;

        int child=0;
        int cookie=0;
    
        while(child < n && cookie <m){
            if(g[child] <= s[cookie]){
                count++;
                child++;
            }
            cookie++;
        }
        return count;
    }
}