import java.util.Scanner;

public class Q9 {
    static void pairs(Node head, Node tail, int k){

        while(head != null && tail != null && head.val <= tail.val){
            if(head.val + tail.val == k){
                System.out.println(head.val + " " +tail.val);
                head = head.next;
                tail = tail.prev;
            }
            else if(head.val + tail.val > k){
                tail = tail.prev;
            }
            else{
                head = head.next;
            }
        }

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

        int k = sc.nextInt();

        pairs(head, tail, k);

    }
}
