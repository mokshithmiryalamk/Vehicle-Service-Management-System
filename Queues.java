package HackathonProject;

public class Queues {
    
    Node1[] arr = new Node1[5];
    int front = 0, rear = -1;

    boolean isFull() {
        return rear == arr.length - 1;
    }

    boolean isEmpty() {
        return front > rear;
    }

    void enqueue(Node1 n)
    {
        if (isFull())
        {
            System.out.println("Queue Overflow");
            return;
        }
        arr[++rear] = n;
    }

    Node1 dequeue()
    {
        if (isEmpty())
        {
            System.out.println("Queue Underflow");
            return null;
        }
        return arr[front++];
    }
}