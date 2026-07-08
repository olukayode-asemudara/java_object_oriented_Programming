package airConditioner;

import bankApp.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {
    private AirConditioner airConditioner;

    @BeforeEach
    public void setup(){
        airConditioner = new AirConditioner();
    }

    @Test
    public void testThatICanTurnOnAirConditioner() {
        airConditioner.turnOnDevice();
        assertTrue(airConditioner.isOn());
    }

    @Test
    public void testThatICanTurnOffAirConditioner() {
        airConditioner.turnOnDevice();
        airConditioner.turnOffDevice();

        assertFalse(airConditioner.isOn());
    }

    @Test
    public void testThatICanIncreaseTemperature(){
        airConditioner.turnOnDevice();
        airConditioner.increaseTemperature();

        assertEquals(17, airConditioner.getTemperature());
    }

    @Test
    public void testThatICanIncreaseTemperatureAboveMaxValue30(){
        airConditioner.turnOnDevice();
        for(int index = 0; index <= 35; index++) airConditioner.increaseTemperature();
        assertEquals(30, airConditioner.getTemperature());
    }

    @Test
    public void testThatICanDecreaseTemperature(){
        airConditioner.turnOnDevice();
        airConditioner.increaseTemperature();
        airConditioner.decreaseTemperature();

        assertEquals(16, airConditioner.getTemperature());
    }

    @Test
    public void testThatICanDecreaseTemperatureLessThanMinimumValue16(){
        airConditioner.turnOnDevice();
        for(int index = 16; index >= 10; index--) airConditioner.decreaseTemperature();
        assertEquals(16, airConditioner.getTemperature());
    }
}