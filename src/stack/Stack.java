package stack;

public class Stack {

    private int count;

    private String[] elements = new String[5];

    public boolean isEmpty() {
        return count == 0;
    }

    public void push(String element) {
        elements[count++] = element;
    }

    public String pop() {
        if (isEmpty()) throw new IllegalArgumentException("Empty collection");
        return elements[--count];
    }

    public String peek() {
        if (isEmpty()) {
            throw new IllegalArgumentException("Empty collection");
        }
        return elements[count - 1];
    }
}