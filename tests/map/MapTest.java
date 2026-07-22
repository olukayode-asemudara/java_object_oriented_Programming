package map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {

    private Map map;

    @BeforeEach
    void setUp(){
       map = new Map();
    }

    @Test
    public void testThatMapIsEmpty(){
        assertTrue(map.isEmpty());
    }

    @Test
    public void testThatICanGetSizeOfMap(){
        assertEquals(0, map.size());
    }

    @Test
    public void testThatICanPutElementsInsideMap(){
        map.put("apple", "a sweet fruit");
        assertFalse(map.isEmpty());
        assertEquals(1, map.size());
    }

    @Test
    public void testThatICanCheckWhetherMapContainsKey() {
        map.put("apple", "fruit");

        assertTrue(map.contains("apple"));
    }
}
