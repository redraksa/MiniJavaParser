class MainClass {
    public static void main(String[] args) {
        System.out.println(new ListTester().run());
    }
}

class ListTester {
    public int run() {
        ListNode head;
        ListNode node2;
        ListNode node3;
        int dummy;

        head = new ListNode();
        node2 = new ListNode();
        node3 = new ListNode();

        dummy = head.init(10);
        dummy = node2.init(20);
        dummy = node3.init(30);

        dummy = head.setNext(node2);
        dummy = node2.setNext(node3);

        System.out.println(head.getValue());
        System.out.println(head.getNext().getValue());
        System.out.println(head.getNext().getNext().getValue());

        if (head.contains(20)) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        return 0;
    }
}

class ListNode {
    public int value;
    public ListNode next;
    public boolean hasNext;

    public int init(int v) {
        value = v;
        hasNext = false;
        return 0;
    }

    public int setNext(ListNode n) {
        next = n;
        hasNext = true;
        return 0;
    }

    public int getValue() {
        return value;
    }

    public ListNode getNext() {
        return next;
    }

    public boolean contains(int target) {
        ListNode current;
        boolean found;
        boolean keepGoing;

        current = this;
        found = false;
        keepGoing = true;

        while (keepGoing) {
            if (current.getValue() == target) {
                found = true;
                keepGoing = false;
            } else {
                if (current.getHasNext()) {
                    current = current.getNext();
                } else {
                    keepGoing = false;
                }
            }
        }
        return found;
    }

    public boolean getHasNext() {
        return hasNext;
    }
}
