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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left == right){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevLeft = dummy;

        for(int i=1; i< left; i++){
            prevLeft = prevLeft.next;
        }
        ListNode curr = prevLeft.next;
        ListNode prev = null;
        for(int i=0; i<=right - left; i++){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode leftNode = prevLeft.next;
        prevLeft.next = prev;
        leftNode.next = curr;
        return dummy.next;
    }
}

// Ok so this was a Brute force approach of complexity O(2n) and the above is the optimal approach with Inplace Logic.

// class Solution {
//     public ListNode reverseBetween(ListNode head, int left, int right) {
//         ListNode temp = head;
//         List<Integer> list = new ArrayList<>();
//         int flag = 0;
//         int count = 0;
//         while(temp != null){
//             count++;
//             if(count == left){
//                 flag = 1;
//             }
//             if(flag == 1){
//                 list.add(temp.val);
//             }
//             if(count == right){
//                 flag = 0;
//             }
//             temp = temp.next;
//         }
//         int i = list.size()-1;
//         count=0;
//         temp = head;
//         while(temp != null || i>=0){
//             count++;
//             if(count == left){
//                 flag = 1;
//             }
//             if(count == right){
//                 flag = 0;
//                 temp.val = list.get(i);
//                 i--;
//             }
//             if(flag == 1){
//                 temp.val = list.get(i);
//                 i--;
//             }
//             temp = temp.next;
//         }
//         return head;
//     }
// }