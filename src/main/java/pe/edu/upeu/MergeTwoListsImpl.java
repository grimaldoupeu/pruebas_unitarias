package pe.edu.upeu;


public class MergeTwoListsImpl implements MergeTwoLists {

    @Override
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Casos base: si alguna lista es null
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }

        // Crear un nodo dummy para facilitar la construcción
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        // Mientras ambas listas tengan elementos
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

        return dummy.next;
    }

    @Override
    public ListNode createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }

        return head;
    }

    @Override
    public int[] toArray(ListNode head) {
        if (head == null) {
            return new int[0];
        }

        // Contar el número de nodos
        int count = 0;
        ListNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Crear el array y llenarlo
        int[] result = new int[count];
        temp = head;
        int index = 0;
        while (temp != null) {
            result[index++] = temp.val;
            temp = temp.next;
        }

        return result;
    }

    @Override
    public String printList(ListNode head) {
        if (head == null) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        ListNode current = head;
        while (current != null) {
            sb.append(current.val);
            if (current.next != null) {
                sb.append(",");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}