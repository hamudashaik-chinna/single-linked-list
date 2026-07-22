public class SinglyLinkedList {
    // The head pointer stores the entry point of the linked list
    private Node head;

    // 1. Defining the Node Structure
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // 2. INSERTION OPERATIONS
    
    // Insert a new node at the very beginning (Time Complexity: O(1))
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert a new node at the end (Time Complexity: O(n))
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // 3. DELETION OPERATIONS
    
    // Delete the first node (Time Complexity: O(1))
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        head = head.next;
    }

    // Delete the last node (Time Complexity: O(n))
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    // 4. UTILITY OPERATIONS
    
    // Search for a specific value (Time Complexity: O(n))
    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Traverse and display the entire list (Time Complexity: O(n))
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // 5. TEST DRIVE
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        System.out.println("--- Inserting Elements ---");
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBeginning(5);
        list.display(); // Output: 5 -> 10 -> 20 -> 30 -> null

        System.out.println("\n--- Searching Elements ---");
        System.out.println("Is 20 present? " + list.search(20)); // Output: true
        System.out.println("Is 40 present? " + list.search(40)); // Output: false

        System.out.println("\n--- Deleting Elements ---");
        list.deleteFromBeginning();
        list.display(); // Output: 10 -> 20 -> 30 -> null

        list.deleteFromEnd();
        list.display(); // Output: 10 -> 20 -> null
    }
}
