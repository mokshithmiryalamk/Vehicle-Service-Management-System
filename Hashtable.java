package HackathonProject;

public class Hashtable {

    Node1[] table = new Node1[10];

    int hash(int key) {
        return key % table.length;
    }

    void insert(Node1 r)
    {
        int index = hash(r.VID);
        int start = index;

        while (table[index] != null)
        {
            index = (index + 1) % table.length;

            if (index == start)
            {
                System.out.println("Hashtable Full");
                return;
            }
        }

        table[index] = r;
    }

    
    void display()
    {
        for (int i = 0; i < table.length; i++)
        {
            if (table[i] != null)
                System.out.println("Index " + i + " -> Vehicle ID: " + table[i].VID);
            else
                System.out.println("Index " + i + " -> Empty");
        }
    }
}