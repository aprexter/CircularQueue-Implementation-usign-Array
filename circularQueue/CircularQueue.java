package Queue.circularQueue;

public class CircularQueue {
    int []ar;
    int n=0;
    int size;

    public CircularQueue(int size){
        this.size=size;
        ar=new int[size];

    }
    int front=0;
    int rear=-1;
    public void push(int data){
        //to insert the data
        if(n!=size){
            rear=(rear+1)%size;
            ar[rear]=data;
            n++;
        }else
            System.out.println("Queue is full");
    }
    public void pop(){
        //remove the data
        if(!checkEmpty()){
            front =(front+1)%size;
            n--;
        }else {
            System.out.println("Queue is empty");
        }
    }
    public int peek(){
       //peek cna be known as enqueue
        if(!checkEmpty()){
            return ar[front];
        }else
            System.out.println("queue is empty");
        return 0;
    }
    public boolean checkEmpty(){
        return n==0;
    }
    public boolean checkFull(){
       return  n==size;
    }
}
