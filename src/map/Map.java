package map;

public class Map {
    private int count = 0;
    private MapEntry[] elements = new MapEntry[5];

    public boolean isEmpty() {
        return count == 0;
    }

    public int size(){
        return count;
    }

    public void put(String key, String value) {
        for (int index = 0; index < count; index++) {
            if (elements[index].getKey().equals(key)) {
                elements[index].setValue(value);
                return;
            }
        }
        elements[count] = new MapEntry(key, value);
        count++;
    }

    public boolean contains(String key) {
        for(int index = 0; index < elements.length; index++){
            if(elements[index].getKey().equals(key)) return true;
        }
        return false;
    }
}
