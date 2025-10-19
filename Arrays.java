import java.util.Arrays;
import java.util.EmptyStackException;

public class StringStack {
    private static final int DEFAULT = 2;
    private int top;
    private String[] stack;

    // No-Argument Constructor
    public StringStack() {
        this(DEFAULT);
    }

    // Constructor with initial size
    public StringStack(int initialSize) {
        top = 0;
        stack = new String[initialSize];
    }

    // size method
    public int size() {
        return top;
    }

    // push method
    public void push(String element) {
        if (size() == stack.length)
            expand();
        stack[top] = element;
        top++;
    }

    // pop method
    public String pop() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            String result = stack[--top];
            stack[top] = null;
            return result;
        }
    }

    // peek method
    public String peek() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            return stack[top - 1];
    }

    // isEmpty method
    public boolean isEmpty() {
        return top == 0;
    }

    // expand method
    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    // display method
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            System.out.println("Elements of the stack:");
            for (int i = 0; i < top; i++) {
                System.out.println(stack[i]);
            }
            System.out.println();
        }
    }

    // main method for testing
    public static void main(String[] args) {
        StringStack s = new StringStack();

        s.push("Adna");
        s.push("Hamdi");
        s.push("Muna");

        s.display();

        System.out.println("Top element: " + s.peek());
        System.out.println("Popped element: " + s.pop());
        System.out.println("Is Empty? " + s.isEmpty());
        System.out.println("Size: " + s.size());
        s.display();
    }
}

