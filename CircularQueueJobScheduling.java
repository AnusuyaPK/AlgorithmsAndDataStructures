/*
Circular Queue
1.enqueue
2.dequeue
3.display 
4.how it overcomes drawback of linear queue
*/
class CircularQueue2
{
	String[] queue = new String[5];
    int capacity = 5;
    int front = -1;
    int rear = -1;

    void enqueue(String value) {
        System.out.println("Enqueue: "+value);
        if(!isFull()){
            if(front == -1 && rear == -1) {
                front = (front+1)%capacity;
            }
            rear = (rear+1)%capacity;
            queue[rear] = value;
            System.out.println(value + " Enqueued successfully");
            return;
        }
        System.out.println("The queue is full.");

    }

    void dequeue(){
        System.out.println("Dequeue:");
        if(!isEmpty()) {
            System.err.println("Elemnt "+queue[front]+" is dequeued successfully");
            // handle complete empty case
            if(front == rear) {
                front = -1;
                rear = -1;
            } else {
                front = (front+1)%capacity;
            }
            return;
        }
        System.err.println("Queue is empty");
    }

    boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    boolean isFull() {
        return (rear+1)%capacity == front;
    }

	void display() {
        if(isEmpty()){
            System.out.println("The Queue is empty");
            return;
        }
        int temp = front;
        while( (temp)%capacity != rear ) {
            System.out.print(queue[(temp)%capacity] + " ");
            temp+=1;
        }
        System.out.print(queue[rear]);
        System.out.println();
    }
}
  
public class CircularQueueJobScheduling {
    public static void main(String[] args) {
        CircularQueue2 queue = new CircularQueue2();
        queue.enqueue("job 1");
        queue.enqueue("job 2");
        queue.enqueue("job 3");
        queue.enqueue("job 4");
        queue.display();
        boolean isFull = queue.isFull();
        printIsFull(isFull);
        queue.enqueue("job 5");
        isFull = queue.isFull();
        printIsFull(isFull);
        queue.dequeue();
        queue.dequeue();
        queue.display();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        boolean isEmpty = queue.isEmpty();
        printIsEmpty(isEmpty);
    }
    public static void printIsFull(boolean isFull){
        if(isFull) {
            System.out.println("Queue is full");
        } else {
            System.out.println("Queue is not full");
        }
    }
    public static void printIsEmpty(boolean isEmpty){
        if(isEmpty) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }
    }
}
