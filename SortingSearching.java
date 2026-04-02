package HackathonProject;

public class SortingSearching 
{
    LinkedList list;

    public SortingSearching(LinkedList list)
    {
        this.list = list;
    }

    
    void linearSearch(String name)
    {
        Node1 temp = list.head;

        while (temp != null)
        {
            if (temp.OwnerN.equals(name))
            {
                System.out.println("Record Found: " + temp.OwnerN);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Record Not Found");
    }

    
    void binarySearch(int id)
    {
        Node1[] arr = list.toArray();

        
        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = 0; j < arr.length - i - 1; j++)
            {
                if (arr[j].VID > arr[j + 1].VID)
                {
                    Node1 temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int l = 0, r = arr.length - 1;

        while (l <= r)
        {
            int mid = (l + r) / 2;

            if (arr[mid].VID == id)
            {
                System.out.println("Record Found with ID: " + id);
                return;
            }
            else if (arr[mid].VID < id)
                l = mid + 1;
            else
                r = mid - 1;
        }

        System.out.println("Record Not Found");
    }

    
    void BSort()
    {
        Node1[] arr = list.toArray();

        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = 0; j < arr.length - i - 1; j++)
            {
                if (arr[j].DATE.compareTo(arr[j + 1].DATE) > 0)
                {
                    Node1 temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        list.fromArray(arr);
    }

    
    void insertionsort()
    {
        Node1[] arr = list.toArray();

        for (int i = 1; i < arr.length; i++)
        {
            Node1 key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].VID > key.VID)
            {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        list.fromArray(arr);
    }

    
 // 🔹 QUICK SORT (ID)
    void quickSort()
    {
        Node1[] arr = list.toArray();
        quick(arr, 0, arr.length - 1);  // si=0, ei=last index
        list.fromArray(arr);
    }

    // Recursive quick sort
    void quick(Node1[] arr, int si, int ei)
    {
        if (si < ei)  // more than one element
        {
            int mi = partition(arr, si, ei);  
            quick(arr, si, mi - 1);           
            quick(arr, mi + 1, ei);           
        }
    }

    // Partition method
    int partition(Node1[] arr, int si, int ei)
    {
        Node1 pivot = arr[ei];  
        int i = si - 1;

        for (int j = si; j < ei; j++)
        {
            if (arr[j].VID < pivot.VID)
            {
                i++;
                Node1 temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Node1 temp = arr[i + 1];
        arr[i + 1] = arr[ei];
        arr[ei] = temp;

        return i + 1;  
    }
}