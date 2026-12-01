class Solution {
    fun longestPalindrome(s: String): String {
      var res = ""
      var resLen = 0
      for(i in s.indices){
        var left = i
        var right = i
        while(left >=0 && right <=s.lastIndex && s[left]==s[right]){
            if(right-left+1 > resLen){
            res = s.substring(left,right+1)
            resLen = right-left+1
            }
            left--
            right++
        }
        left = i
        right = i+1
         while(left >=0 && right <=s.lastIndex && s[left]==s[right]){
            if(right-left+1 > resLen){
            res = s.substring(left,right+1)
            resLen = right-left+1
            }
            left--
            right++
        }
      }
      return res

    }
}
