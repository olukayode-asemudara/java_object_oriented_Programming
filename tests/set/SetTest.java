package set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetTest {

    private Set set;

    @BeforeEach
    void setUp() {
        set = new Set();
    }

    @Test
    public void testThatTestIsEmpty(){
        assertTrue(set.isEmpty());
    }

    @Test
    public void testThatICanAddItemToSet(){
        set.add(5);
        assertEquals(1,set.size());
    }

    @Test
    public void testThatICanRemoveSpecificElementFromSet(){
        set.add(5);
        set.add(4);
        set.remove(5);

        assertEquals(1, set.size());
    }

    @Test
    public void testThatICanRemoveAllElementFromSet(){
        set.add(5);
        set.add(4);
        set.add(6);
        set.removeAll();

        assertEquals(0, set.size());
    }
}
