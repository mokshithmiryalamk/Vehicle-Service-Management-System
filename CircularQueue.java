package HackathonProject;

public class CircularQueue {

    Node1[] arr = new Node1[6];
    int front = 0, rear = 0, size = 0;

    void enqueue(Node1 n)
    {
        if (size == arr.length)
        {
            System.out.println("Queue Overflow");
            return;
        }

        arr[rear] = n;
        rear = (rear + 1) % arr.length;
        size++;
    }

    Node1 dequeue()
    {
        if (size == 0)
        {
            System.out.println("Queue Underflow");
            return null;
        }

        Node1 n = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return n;
    }
}