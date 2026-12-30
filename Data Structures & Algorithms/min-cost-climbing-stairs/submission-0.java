class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        if(n <= 1){
            return cost[0];
        }
        int first = cost[0];
        int second = cost[1];
        int curr = 0;

        for(int i=2;i<n;i++){
            curr = Math.min(first, second) + cost[i];
            first = second;
            second = curr;
        }
        return Math.min(first, second);
    }
}
/**
cost = [1,2,1,2,1,1,1]
       [1 1 1 1 ] 
        0 1 2 3 4 5 6
*/