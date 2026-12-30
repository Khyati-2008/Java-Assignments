import java.util.Scanner;

public class Q3 {
    static void addAt(Node head, int val, int p){
        Node temp = head;
        while(p-- != 0){
            temp = temp.next;
        }

        Node newNode = new Node(val);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Nodes : ");
        int n = sc.nextInt();

        Node head = null, tail = null;
        for(int i = 0; i < n; i++){
            Node newNode = new Node(sc.nextInt());
            if(head == null){
                head = newNode;
            }
            else{
                tail.next = newNode;
                newNode.prev = tail;
            }
            tail = newNode;
        }

        int val = sc.nextInt();
        int p = sc.nextInt();

        addAt(head, val, p);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp= temp.next;
        }
        System.out.println();

        temp = tail;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp= temp.prev;
        }
        System.out.println();

    }
}
