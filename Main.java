package HackathonProject;

import java.io.FileWriter;
import java.io.FileReader;
import java.util.Scanner;

public class Main {

    static LinkedList list = new LinkedList();
    static Stacks stack = new Stacks();
    static Queues queue = new Queues();
    static CircularQueue cqueue = new CircularQueue();
    static PriorityQ pq = new PriorityQ();
    static Hashtable ht = new Hashtable();

    
    static {
        System.out.println("======================================");
        System.out.println("   VEHICLE SERVICE MANAGEMENT SYSTEM  ");
        System.out.println("======================================\n");
    }

    
    static void saveToFile()
    {
        if (list.head == null)
        {
            System.out.println("No records to save");
            return;
        }

        try {
            FileWriter fw = new FileWriter("data.txt");
            Node1 temp = list.head;

            while (temp != null)
            {
                fw.write(temp.VID + "," + temp.OwnerN + "\n");
                temp = temp.next;
            }

            fw.close();
            System.out.println("Records saved successfully");
        }
        catch (Exception e)
        {
            System.out.println("Error saving file");
        }
    }

    
    static void loadFromFile()
    {
        try {
            FileReader fr = new FileReader("data.txt");
            Scanner fileScanner = new Scanner(fr);

            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                int vid = Integer.parseInt(data[0]);
                String name = data[1];

                Node1 obj = new Node1(vid, "2026-01-01", name, "Loaded", 0.0, 1);
                list.add(obj);
            }

            fileScanner.close();
            System.out.println("Data loaded successfully");
        }
        catch (Exception e)
        {
            System.out.println("Error loading file");
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int ch;

        do
        {
            System.out.println("========= MENU =========");
            System.out.println("1. Add Record");
            System.out.println("2. Display Records");
            System.out.println("3. Search Record");
            System.out.println("4. Sort Records");
            System.out.println("5. Queue Processing");
            System.out.println("6. Priority Handling");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Fast Access (Hashing)");
            System.out.println("9. Save to File");
            System.out.println("10. Load from File");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: "); 
            ch = sc.nextInt();
            sc.nextLine(); 

            switch (ch)
            {
                
                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    int vid = sc.nextInt();
                    sc.nextLine(); 

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Service Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Cost: ");
                    String costInput = sc.nextLine();  
                    double cost = Double.parseDouble(costInput);

                    System.out.print("Enter Priority (1-3): ");
                    int pri = sc.nextInt();
                    sc.nextLine(); 

                    Node1 obj = new Node1(vid, date, name, type, cost, pri);

                    list.add(obj);
                    stack.push(obj);
                    queue.enqueue(obj);
                    cqueue.enqueue(obj);
                    pq.insert(obj);
                    ht.insert(obj);

                    System.out.println("Record added successfully");
                    break;

                
                case 2:
                    if (list.head == null)
                        System.out.println("No records available");
                    else
                        list.display();
                    break;

                
                case 3:
                    if (list.head == null)
                    {
                        System.out.println("No records available");
                        break;
                    }

                    SortingSearching ss = new SortingSearching(list);

                    System.out.println("1. Linear Search (Name)");
                    System.out.println("2. Binary Search (ID)");
                    System.out.print("Enter your choice: "); 
                    int s = sc.nextInt();
                    sc.nextLine();

                    if (s == 1)
                    {
                        System.out.print("Enter Name: ");
                        ss.linearSearch(sc.nextLine());
                    }
                    else if (s == 2)
                    {
                        System.out.print("Enter ID: ");
                        ss.binarySearch(sc.nextInt());
                        sc.nextLine();
                    }
                    else
                    {
                        System.out.println("Invalid choice! Enter 1 or 2.");
                    }
                    break;

                
                case 4:
                    if (list.head == null)
                    {
                        System.out.println("No records to sort");
                        break;
                    }

                    SortingSearching ss1 = new SortingSearching(list);

                    System.out.println("1. Bubble Sort (Date)");
                    System.out.println("2. Insertion Sort (ID)");
                    System.out.println("3. Quick Sort (ID)");
                    System.out.print("Enter your choice: "); 
                    int sort = sc.nextInt();
                    sc.nextLine();

                    if (sort == 1)
                        ss1.BSort();
                    else if (sort == 2)
                        ss1.insertionsort();
                    else if (sort == 3)
                        ss1.quickSort();
                    else
                        System.out.println("Invalid choice! Enter 1, 2, or 3.");

                    System.out.println("Sorting completed");
                    break;

                
                case 5:
                    Node1 served = queue.dequeue();
                    if (served != null)
                        System.out.println("Processed Vehicle ID: " + served.VID);
                    else
                        System.out.println("Queue is empty");
                    break;

                
                case 6:
                    Node1 high = pq.remove();
                    if (high != null)
                        System.out.println("Highest Priority Vehicle: " + high.VID);
                    else
                        System.out.println("No priority records");
                    break;

                
                case 7:
                    Node1 undone = stack.pop();
                    if (undone != null)
                        System.out.println("Undo done for Vehicle ID: " + undone.VID);
                    else
                        System.out.println("Nothing to undo");
                    break;

                
                case 8:
                    ht.display();
                    break;


                case 9:
                    saveToFile();
                    break;


                case 10:
                    loadFromFile();
                    break;

                case 11:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 11.");
            }

        } while (ch != 11);

        sc.close();
    }
}