class Solution {
    fun characterReplacement(s: String, k: Int): Int {
       val set = s.toSet()
       var res = 0
       for(char in set){
        var left = 0
        var count = 0
        for(right in s.indices){
            if(s[right] == char){
                count++
            }
            while((right-left+1)-count > k){
                if(s[left]==char){
                    count--
                }
                left++
            }
            res = maxOf(res,right-left+1)
        }
        
       }
       return res
    }
}
