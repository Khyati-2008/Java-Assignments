import java.util.Scanner;

public class Q5 {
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


        // reverse
        Node curr = head, temp = null;

        while(curr != null){
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;

            curr = curr.prev;
        }

        Node t = tail;
        tail = head;
        head = t;


        while(t != null){
            System.out.print(t.val + " ");
            t= t.next;
        }
        System.out.println();

        t = tail;
        while(t != null){
            System.out.print(t.val + " ");
            t= t.prev;
        }
        System.out.println();


    }
}
