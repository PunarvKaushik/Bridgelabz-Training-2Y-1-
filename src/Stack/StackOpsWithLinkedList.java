package Stack;
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
    public class StackOpsWithLinkedList {
        Node top = null;

        public void push(int x) {
            Node newNode = new Node(x);
            newNode.next = top;
            top = newNode;
        }

        public void display() {

            Node temp = top;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }

        public void peek(){
            if(top==null){
                System.out.println("Stack Empty");
                return;
            }
            System.out.println("Top Element : "+top.data);
        }

        public void pop(){
            if(top==null){
                System.out.println("Stack Empty");
                return;
            }
            System.out.println("Poped Element : "+top.data);
            top=top.next;
        }

        public static void main(String[] args){
            StackOpsWithLinkedList st=new StackOpsWithLinkedList();
            st.push(10);
            st.push(20);
            st.push(30);
            st.push(40);
            st.push(50);
            st.display();
            System.out.println();
            st.peek();
            st.pop();
            System.out.print("Stack After Pop : ");
            st.display();
        }
    }

