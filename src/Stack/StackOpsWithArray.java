package Stack;

public class StackOpsWithArray {
    int top;
    int a[];

    public StackOpsWithArray(int size){
        this.top=-1;
        this.a = new int[size];
    }

    public void push(int value){
        if(top==a.length-1){
            System.out.println("Stack full");
            return;
        }
        a[++top]=value;
    }

    public void display(){
        if(top==-1){
            System.out.println("Stack Empty");
            return;
        }
        for(int i=top;i>=0;i--){
            System.out.print(a[i]+" ");
        }
    }

    public void peek(){
        if(top==-1){
            System.out.println("Stack Empty");
            return;
        }
        System.out.println("Top Element : "+a[top]);
    }

    public void pop(){
        if(top==-1){
            System.out.println("Stack Empty");
            return;
        }
        System.out.println("Poped Element : "+a[top]);
        top--;
    }
    public static void main(String[] args){
        StackOpsWithArray st=new StackOpsWithArray(10);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);
        st.push(80);
        st.push(90);
        st.push(100);
        st.display();
        System.out.println();
        st.peek();
        st.pop();
        System.out.print("Stack after Pop : ");
        st.display();
    }
}
