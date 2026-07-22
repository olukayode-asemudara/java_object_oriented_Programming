package arrayList;

public class ArrayList {
    private int count;
    private int[] elements = new int[5];

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public int get(int index) {
        return elements[index];
    }

    public void add(int number){
        elements[count++] = number;
    }

    public void set(int index, int number){
        elements[index] = number;
    }

    public boolean contains(int number) {
        for (int index = 0; index < count; index++) {
            if (elements[index] == number) {
                return true;
            }
        }
        return false;
    }

    public int getFirst() {
        if (isEmpty()) {
            throw new IllegalArgumentException("ArrayList is empty");
        }
        return elements[0];
    }

    public int getLast() {
        if (isEmpty()) {
            throw new IllegalArgumentException("ArrayList is empty");
        }
        return elements[count - 1];
    }

    public int indexOf(int number) {
        for (int index = 0; index < count; index++) {
            if (elements[index] == number) {
                return index;
            }
        }
        return -1;
    }
}
