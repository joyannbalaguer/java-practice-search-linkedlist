public class SearchLinkedList {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
        }
    }

    void insert(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    boolean search(int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key)
                return true;
            current = current.next;
        }
        return false;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SearchLinkedList list = new SearchLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.display();

        System.out.println("Searching 20: " + list.search(20));
        System.out.println("Searching 40: " + list.search(40));
    }
}
