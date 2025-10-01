package pe.edu.upeu;

public class ListNode {
    public int val;           // ← int, no boolean
    public ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    public int getVal() {     // ← retorna int
        return val;
    }

    public ListNode getNext() { // ← retorna ListNode
        return next;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public void setNext(ListNode next) {
        this.next = next;
    }
}