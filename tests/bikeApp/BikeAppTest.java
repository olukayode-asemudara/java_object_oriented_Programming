package bikeApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeAppTest {
    private BikeApp bajaj;

    @BeforeEach
    public void setup(){
        bajaj = new BikeApp();
    }

    @Test
    public void testThatIHaveBikeAndICanTurnItOn(){
        bajaj.turnOnBike();
        assertTrue(bajaj.isOn());
    }

    @Test
    public void testThatIHaveABikeAndICanTurnItOff(){
        bajaj.turnOnBike();
        bajaj.turnOffBike();
        assertFalse(bajaj.isOn());
    }

    @Test
    public void testThatICanAccelerateMyBikeAndSwitchToGearOne(){
        bajaj.turnOnBike();
        for(int index = 1; index < 20; index++) bajaj.accelerate();
        assertEquals(20, bajaj.checkSpeed());
        assertEquals(1,bajaj.getCurrentGear());
    }

    @Test
    public void testThatICanAccelerateMyBikeAndSwitchToGearTwo(){
        bajaj.turnOnBike();
        for(int index = 1; index <= 21; index++) bajaj.accelerate();
        assertEquals(21, bajaj.checkSpeed());
        assertEquals(2, bajaj.getCurrentGear());
    }
}
