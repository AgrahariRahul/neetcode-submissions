class Solution {
    fun coinChange(coins: IntArray, amount: Int): Int {
      val dp = IntArray(amount+1){amount+1}
      dp[0] = 0
      var minCoin = -1
// 1,5,10 , amont = 10
      for(a in 1..amount){
        for(c in coins){
            if(a-c >= 0){
                dp[a] = minOf(dp[a], 1+dp[a-c])
               // println("dp[${a}] -> ${dp[a]}")
            }
        }
      }
      return if(dp[amount] > amount) -1 else dp[amount]
    }
}
