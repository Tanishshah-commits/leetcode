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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode list = new ListNode();
        ListNode temp = list;
        int s1 = 0;
        int s2 = 0;
        int carry = 0;
        while((l1 != null) && (l2 != null )){
            s1 = l1.val;
            s2 = l2.val;
            int sum = s1+s2+carry;
           
            if((sum )< 10){
                list.val = (sum);
                carry = 0;
            }
            else{
                int l = sum%10;
                list.val = l;
                carry = sum/10;
            }
            l1 = l1.next;
            l2 = l2.next;
            if(l1!=null || l2 != null){
                list.next = new ListNode();
                list = list.next;
            }
        }
        while(l1 != null){
            int a = l1.val + carry;
            list.val = a % 10;
            carry = a/10;
            l1 = l1.next;
            if(l1 != null){
                list.next = new ListNode();
                list = list.next;
            }
        }
        while(l2 != null){
            int a = l2.val + carry;
            list.val = a %10;
            carry = a/10;
            l2 = l2.next;
            if(l2 != null){
                list.next = new ListNode();
                list = list.next;
            }
        }
        if(carry != 0){
            list.next = new ListNode();
            list = list.next;
            list.val = carry;
        }
        return temp;
    }
}