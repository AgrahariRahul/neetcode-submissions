class Solution {
    fun countSubstrings(s: String): Int {
      var res = ""
      var resLen = 0
      for(i in s.indices){
        var left = i
        var right = i
        while(left >=0 && right<=s.lastIndex && s[left]==s[right]){
            resLen++
            left--
            right++
        }
        left = i
        right = i+1
        while(left >=0 && right<=s.lastIndex && s[left]==s[right]){
            resLen++
            left--
            right++
        }
      }
      return resLen
    }
}
