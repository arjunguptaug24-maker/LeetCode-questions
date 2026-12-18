
class MyLinkedList {

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    Node head;

    public MyLinkedList() {
        head = null;
    }

    public int get(int index) {

        if (index < 0) return -1;

        Node temp = head;
        int c = 0;

        while (temp != null) {
            if (c == index) {
                return temp.val;
            }

            c++;
            temp = temp.next;
        }

        return -1;
    }

    public void addAtHead(int val) {

        Node node = new Node(val);
        node.next = head;
        head = node;
    }

    public void addAtTail(int val) {

        Node node = new Node(val);

        if (head == null) {
            head = node;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = node;
    }

    public void addAtIndex(int index, int val) {

        if (index < 0) return;

        if (index == 0) {
            addAtHead(val);
            return;
        }

        Node temp = head;
        int c = 0;

        while (temp != null && c < index - 1) {
            temp = temp.next;
            c++;
        }

        if (temp == null) return;

        Node node = new Node(val);
        node.next = temp.next;
        temp.next = node;
    }

    public void deleteAtIndex(int index) {

        if (index < 0 || head == null) return;

        if (index == 0) {
            head = head.next;
            return;
        }

        Node temp = head;
        int c = 0;

        while (temp.next != null && c < index - 1) {
            temp = temp.next;
            c++;
        }

        if (temp.next == null) return;

        temp.next = temp.next.next;
    }
}
