package nigeria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NigeriaTests {

    @Test
    public void testThatLagosBelongsToSouthWest() {
        Nigeria nigeria = new Nigeria("Lagos");
        assertEquals(GeoZones.SOUTH_WEST, nigeria.getGeoZone());
        System.out.println(nigeria.getGeoZone());
    }

    @Test
    public void testThatAbiaBelongsToSouthWest() {
        Nigeria nigeria = new Nigeria("Abia");
        assertEquals(GeoZones.SOUTH_EAST, nigeria.getGeoZone());
        System.out.println(nigeria.getGeoZone());
    }
}