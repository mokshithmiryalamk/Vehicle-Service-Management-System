package HackathonProject;

public class LinkedList {
    
    Node1 head;

    void add(Node1 n)
    {
        if (head == null)
            head = n;
        else 
        {
            Node1 temp = head;
            while (temp.next != null)
                temp = temp.next;

            temp.next = n;
        }
    }

    void display()
    {
        Node1 temp = head;
        int m = 1;

        while (temp != null)
        {
            System.out.println("Customer " + m++);
            System.out.println("Vehicle ID: " + temp.VID);
            System.out.println("Date: " + temp.DATE);
            System.out.println("Owner: " + temp.OwnerN);
            System.out.println("Service: " + temp.STYPE);
            System.out.println("Cost: " + temp.Cost);
            System.out.println("----------------------");

            temp = temp.next;
        }
    }

    int size()
    {
        int count = 0;
        Node1 temp = head;

        while (temp != null)
        {
            count++;
            temp = temp.next;
        }
        return count;
    }

    Node1[] toArray()
    {
        Node1[] arr = new Node1[size()];
        Node1 temp = head;
        int i = 0;

        while (temp != null)
        {
            arr[i++] = temp;
            temp = temp.next;
        }
        return arr;
    }

    void fromArray(Node1[] arr)
    {
        head = null;
        for (Node1 n : arr)
        {
            n.next = null;
            add(n);
        }
    }
}