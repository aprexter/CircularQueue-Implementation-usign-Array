package Queue;

import Queue.circularQueue.CircularQueue;

import java.util.Queue;
import java.util.zip.CheckedInputStream;

public class Main {
    public static void main(String[] args) {
        CircularQueue cq=new CircularQueue(3);
        if(cq.checkEmpty()){
            System.out.println("Empty");
        }
        cq.push(1);
        cq.push(2);
        cq.push(3);
        cq.pop();
        cq.push(4);
        while(!cq.checkEmpty()){
            System.out.println(cq.peek());
            cq.pop();
        }
    }
}
