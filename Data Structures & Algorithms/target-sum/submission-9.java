class Solution {
    int k ;
    int totel ;
    public int findTargetSumWays(int[] nums, int target) {
     k = target;  

 totel = 0;

    for(int i =0 ; i<nums.length ; i++){
        totel+=nums[i];
    }
    
    int[][] dp = new int[nums.length+1][totel * 2 + 1];

    for(int i =0 ; i<=nums.length ; i++){
      Arrays.fill(dp[i] , -1);
    }
    
     return ways(0 , nums , 0 , dp);
    }

    int ways(int i , int[]arr , int sum , int[][] dp){
        
        if(i >= arr.length){
            if(sum == k) return 1;
            return 0;
        }

        if(dp[i][sum + totel] != -1){
            return  dp[i][sum + totel]   ;
        }

        //add cur 
     int add =   ways(i+1 , arr , sum+arr[i] , dp);

     int sub =    ways(i+1 , arr , sum-arr[i] , dp);

     return dp[i][sum + totel] = add + sub;

     }
}
