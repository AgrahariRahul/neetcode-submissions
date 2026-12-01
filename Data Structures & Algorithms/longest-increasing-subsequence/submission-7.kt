class Solution {
    fun lengthOfLIS(nums: IntArray): Int {
   
      val dp = IntArray(nums.size){1}
      for(i in nums.indices){
        for(j in 0 until i){
            if(nums[i] > nums[j]){
                dp[i] = maxOf(dp[i],dp[j]+1)
               
            }
        }
      }
      return dp.maxOrNull()?:0

    }
}
