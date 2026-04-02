package HackathonProject;

public class PriorityQ {

    Node1[] heap = new Node1[100];
    int size = 0;

    void insert(Node1 n)
    {
        heap[size] = n;
        int i = size;

        while (i > 0 && heap[i].Pri > heap[(i - 1) / 2].Pri)
        {
            Node1 temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }
        size++;
    }

    Node1 remove()
    {
        if (size == 0) return null;

        Node1 root = heap[0];
        heap[0] = heap[--size];

        int i = 0;

        while (true)
        {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < size && heap[left].Pri > heap[largest].Pri)
                largest = left;

            if (right < size && heap[right].Pri > heap[largest].Pri)
                largest = right;

            if (largest != i)
            {
                Node1 temp = heap[i];
                heap[i] = heap[largest];
                heap[largest] = temp;
                i = largest;
            }
            else break;
        }
        return root;
    }
}