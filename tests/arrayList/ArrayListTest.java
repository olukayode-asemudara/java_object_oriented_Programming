package arrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest {

    private ArrayList arrayList;

    @BeforeEach
    public void setUp(){
        arrayList = new ArrayList();
    }

    @Test
    public void newArrayListIsEmpty(){
        assertTrue(arrayList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToArrayList() {
        arrayList.add(5);
        assertFalse(arrayList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToArrayListAtChosenIndex() {

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        arrayList.set(1, 15);

        assertEquals(10, arrayList.get(0));
        assertEquals(15, arrayList.get(1));
        assertEquals(30, arrayList.get(2));
    }

    @Test
    public void testThatICanGetArrayListSize() {
        arrayList.add(10);
        arrayList.add(20);

        assertEquals(2, arrayList.size());
    }

    @Test
    public void testThatICanGetAnElementFromArrayList() {
        arrayList.add(5);
        assertEquals(5, arrayList.get(0));
    }

    @Test
    public void testThatICanGetMultipleElementsFromArrayList() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        assertEquals(10, arrayList.get(0));
        assertEquals(20, arrayList.get(1));
        assertEquals(30, arrayList.get(2));
    }

    @Test
    public void testThatArrayListContainsAnElement() {
        arrayList.add(5);
        arrayList.add(10);
        arrayList.add(15);

        assertTrue(arrayList.contains(10));
    }

    @Test
    public void testThatArrayListDoesNotContainAnElement() {
        arrayList.add(5);
        arrayList.add(10);
        arrayList.add(15);

        assertFalse(arrayList.contains(20));
    }

    @Test
    public void testThatICanGetFirstElementInAnArray() {
        arrayList.add(5);
        arrayList.add(10);
        arrayList.add(15);

        assertEquals(5, arrayList.getFirst());
    }

    @Test
    public void testThatICanGetFirstElementInEmptyArrayList() {
        assertThrows(
                IllegalArgumentException.class,
                () -> arrayList.getLast()
        );
    }

    @Test
    public void testThatICanGetLastElementInAnArray() {
        arrayList.add(5);
        arrayList.add(10);
        arrayList.add(15);

        assertEquals(15, arrayList.getLast());
    }

    @Test
    public void getLastOnEmptyArrayListThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> arrayList.getLast()
        );
    }

    @Test
    public void getIndexOfAnElementInTheArray(){
        arrayList.add(5);
        arrayList.add(10);
        arrayList.add(15);

        assertEquals(1, arrayList.indexOf(10));
    }
}

