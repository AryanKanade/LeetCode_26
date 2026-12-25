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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null){
            return head;
        }
        int count = 0;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            count++;
        }
        int pos = count - n;
        if(pos == 0){
            return head.next;
        }
        ListNode curr = head;
        for(int i=1; i<pos; i++){
            curr = curr.next;
        }
        curr.next = curr.next.next;
        return head;
    }
}