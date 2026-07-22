package flipArray;

public class FlippedArray {

    public static int[] flip(int[] array) {
        int index = 0;
        int indexAt = 1;
        for(int count = 0; count < array.length; count +=2){
            System.out.println(array[index]);
            System.out.println(array[indexAt]);
//            int sum = array[index] + array[indexAt];
            index+=2;
            indexAt+=2;
        }
        return array;
    }

    static void main(String[] args) {
        int[] array = {5,2,8,3,1,2};
        flip(array);
    }
}
