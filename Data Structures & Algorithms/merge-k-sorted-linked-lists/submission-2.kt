/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeKLists(lists: Array<ListNode?>): ListNode? {
        if(lists.isEmpty()) return null
       val heap = PriorityQueue<ListNode>(compareBy{
        it.`val`
       })
       for(list in lists){
        if(list!=null)
         heap.offer(list)
       }
       var dummy:ListNode = ListNode(0)
       var res:ListNode? = dummy  
       while(heap.isNotEmpty()){
        val node = heap.poll()
        res?.next = node
        res = res?.next

        node?.next?.let{
            heap.offer(it)
        }
       }
       return dummy?.next
    }
}
