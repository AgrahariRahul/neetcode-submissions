class Solution {
    fun isValid(s: String): Boolean {
      val map = mutableMapOf<Char,Char>(
        '}' to '{',
        ')' to '(',
        ']' to '['
      )

     var stack = ArrayDeque<Char>()
     for(ch in s){
        if(ch in map && stack.isNotEmpty() && stack.getLast() == map[ch]){
            stack.removeLast()
        }else{
            stack.addLast(ch)
        }
     }
     return stack.isEmpty()
    }
}
