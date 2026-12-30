import java.util.Scanner;

public class Q1 {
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
