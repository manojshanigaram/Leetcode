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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode temp=head;
        ListNode temp1=head;
        ListNode temp2=head;
        int c=0;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        if (k > c || k <= 0) return head;
        for(int i=1;i<k;i++){
            temp1=temp1.next;
        }
        for(int i=1;i<=c-k;i++){
            temp2=temp2.next;
        }
        int x=temp1.val;
        temp1.val=temp2.val;
        temp2.val=x;
        return head;
    }
}