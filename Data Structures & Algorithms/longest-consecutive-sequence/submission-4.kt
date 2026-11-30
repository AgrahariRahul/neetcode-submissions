class Solution {
    fun longestConsecutive(nums: IntArray): Int {
       var res = 0
       val set = mutableSetOf<Int>()
       for(num in nums){
        set.add(num)
       }

       for(num in nums){
         var current = num
         var count = 0
         if(current-1 !in set){
           while(current in set){
            count++
            current++
           }
           res = maxOf(res,count)
         }
       }
       return res
    }
}
