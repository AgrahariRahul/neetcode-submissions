class Solution {
    fun eraseOverlapIntervals(intervals: Array<IntArray>): Int {
      val sortedIntervals = intervals.sortedBy{it[0]}
      var count = 0
       val res = mutableListOf<IntArray>()
       for(interval in sortedIntervals){
        if(res.isNotEmpty() && res.last()[1] > interval[0]){
            res.last()[1] = minOf(res.last()[1],interval[1])
            count++
        }else{
            res.add(interval)
        }
       }
       return count
    }
}
