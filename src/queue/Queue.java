package queue;

public class Queue {

    private int count;
    private String[] elements = new String[5];

    public boolean isEmpty() {
        return count == 0;
    }

    public void add(String element) {
        if (count == elements.length) throw new IllegalStateException("Queue is full");
        if (element == null) throw new NullPointerException("Queue cannot take a null element");

        elements[count++] = element;
    }

    public void remove(String element) {
        if (count == 0) {
            throw new IllegalStateException("Queue is empty");
        }

        elements[count--] = element;
    }
}