class Node {
    int val;
    Node next;

    Node(int val){
        this.val = val;
        this.next = null;
    }
}

public class MergeLists {

    public static Node merge(Node l1, Node l2){
        Node dummy = new Node(-1);
        Node temp = dummy;

        while(l1 != null && l2 != null){
            if(l1.val <= l2.val){
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }

        if(l1 != null) temp.next = l1;
        else temp.next = l2;

        return dummy.next;
    }

    public static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args){
        Node l1 = new Node(1);
        l1.next = new Node(3);
        l1.next.next = new Node(5);

        Node l2 = new Node(2);
        l2.next = new Node(4);
        l2.next.next = new Node(6);

        Node result = merge(l1, l2);
        print(result);
    }
}