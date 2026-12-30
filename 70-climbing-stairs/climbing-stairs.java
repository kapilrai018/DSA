class Solution {
    public int climbStairs(int n) {
       if (n <= 2) {
            return n;
        }

        int prev = 1;
        int curr = 2;

        for (int step = 3; step <= n; step++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }

        return curr;
        // if(n==1){
        //    return 1;
        // }
        // if(n==2){
        //     return 2;
        // }

        // int ans=climbStairs(n-1) + climbStairs(n-2);
        
        //  return ans;
    }
}