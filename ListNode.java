// import java.util.ArrayList;
// import java.util.Collections;
public class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    // had to use copilot for this
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode current = this;
        sb.append("[");
        while (current != null) {
            sb.append(current.val);
            if (current.next != null)
                sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}

// class LinkedListToArrayList {
// public static ArrayList<Integer> convertListNodeToArray(ListNode list1) {
// ArrayList<Integer> arrayList = new ArrayList<>();
// ListNode current = list1;
// while (current != null) {
// arrayList.add(current.val);
// current = current.next;
// }
// return arrayList;
// }
// }

class Solution {
    // public static ArrayList<Integer> mergeTwoLists(ArrayList<Integer> result1,
    // ArrayList<Integer> result2) {
    // ArrayList<Integer> array = new ArrayList<>(result1);
    // array.addAll(result2);
    // return array;
    // }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode list3 = new ListNode(0, null);
        ListNode current = list3;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return list3.next;
    }

    public static void main(String[] args) {
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4, null)));
        ListNode list2 = new ListNode(1, new ListNode(3, new ListNode(4, null)));
        Solution solution = new Solution();
        ListNode list3 = solution.mergeTwoLists(list1, list2);
        System.out.println(list3.toString());
        // ArrayList<Integer> result1 =
        // LinkedListToArrayList.convertListNodeToArray(list1);
        // ArrayList<Integer> result2 =
        // LinkedListToArrayList.convertListNodeToArray(list2);
        // ArrayList<Integer> result3 = Solution.mergeTwoLists(result1, result2);
        // Collections.sort(result3);
        // System.out.println(result3);
        // }
    }
}