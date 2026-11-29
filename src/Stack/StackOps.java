package Stack;

public class StackOps {
    int arr[]=new int[5];
    int top=0;

    public void push(int data){
        arr[top]=data;
        top++;
    }

    public void display(){
        for(int i : arr){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args){
        StackOps s1=new StackOps();
        s1.push(10);
        s1.push(20);

        s1.display();
    }
}
