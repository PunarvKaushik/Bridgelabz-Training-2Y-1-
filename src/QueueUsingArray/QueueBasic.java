package QueueUsingArray;

public class QueueBasic {
    int[] a=new int[5];
    int size;
    int front;
    int rear;

    public void enQueue(int data){
        if(rear==a.length){
            System.out.println("Queue is Full");
            return;
        }
        a[rear++]=data;
        size++;
    }

    public void diaplayOueue(){
        if(rear==0){
            System.out.println("Queue is Empty");
            return;
        }
        for(int i=front;i<rear;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }

    public void deQueue(){
        if(size ==0){
            System.out.println("Queue is Empty");
            return;
        }
        int data=a[front];
        front++;
        size--;
        System.out.println("Removed Element : "+data);
    }

    public static void main(String[] args){
        QueueBasic obj=new QueueBasic();
        obj.enQueue(10);
        obj.enQueue(20);
        obj.enQueue(30);
        obj.enQueue(40);
        obj.enQueue(50);
        obj.diaplayOueue();


    }
}
