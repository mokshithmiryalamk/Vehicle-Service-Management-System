package HackathonProject;

public class Stacks {
    
    Node1[] stack = new Node1[100];
    int top = -1;

    void push(Node1 v)
    {
        if (top == stack.length - 1)
        {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = v;
    }

    Node1 pop()
    {
        if (top == -1)
        {
            System.out.println("Stack Underflow");
            return null;
        }
        return stack[top--];
    }
}