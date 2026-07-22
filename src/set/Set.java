package set;

public class Set {
    private int count;
    private int[] numbers = new int[5];

    public boolean isEmpty(){
        return count == 0;
    }

    public int size(){
        return count;
    }

    public void add(int number) {
        for (int index = 0; index < count; index++) {
            if (numbers[index] == number) {
                return;
            }
        }
        numbers[count++] = number;
    }

    public void remove(int number) {
        boolean found = false;
        for (int index = 0; index < count - 1; index++) {
            if (numbers[index] == number) {
                found = true;
            }
            if (found) {
                numbers[index] = numbers[index + 1];
            }
        }
        if (found) {
            count--;
            numbers[count] = 0;
        }
    }

    public void removeAll(){
        for (int index = 0; index < count; index++) {
            numbers[index] = 0;
        }
        count = 0;
    }
}
