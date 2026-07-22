package flipArray;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TestFlipArray {

    @Test
    public void testToFlipIndexsesInArray(){
        FlippedArray flipArray = new FlippedArray();

        int[] array = {2,4,3,8,2,1};
        int[] result = {5,2,8,3,1,2};
        assertArrayEquals(flipArray.flip(array), result);
    }
}
