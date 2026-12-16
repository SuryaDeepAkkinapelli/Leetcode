/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public void reverse(ListNode prev, ListNode start, ListNode end){
        ListNode next = end.next;
        if(prev != null)
        prev.next = end;
        end.next = start;
        start.next = next;
    }
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null)return head;
        ListNode curr = head, prev =null;
        head = head.next;
        while(curr != null && curr.next != null){
            reverse(prev, curr, curr.next);
            prev = curr;
            curr = curr.next;
        }

        return head;
        
    }
}