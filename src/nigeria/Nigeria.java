package nigeria;

public class Nigeria {
    private String state;

    public Nigeria(String state) {
        this.state = state;
    }

    public GeoZones getGeoZone() {

        switch (state.toLowerCase()) {

            case "lagos":
            case "ogun":
            case "oyo":
            case "ondo":
            case "osun":
            case "ekiti":
                return GeoZones.SOUTH_WEST;

            case "abia":
            case "anambra":
            case "ebonyi":
            case "enugu":
            case "imo":
                return GeoZones.SOUTH_EAST;

            case "akwa ibom":
            case "bayelsa":
            case "cross river":
            case "delta":
            case "edo":
            case "rivers":
                return GeoZones.SOUTH_SOUTH;

            case "benue":
            case "fct":
            case "kogi":
            case "kwara":
            case "nasarawa":
            case "niger":
            case "plateau":
                return GeoZones.NORTH_CENTRAL;

            case "adamawa":
            case "bauchi":
            case "borno":
            case "gombe":
            case "taraba":
            case "yobe":
                return GeoZones.NORTH_EAST;

            case "kaduna":
            case "kano":
            case "katsina":
            case "kebbi":
            case "sokoto":
            case "jigawa":
            case "zamfara":
                return GeoZones.NORTH_WEST;

            default: throw new IllegalArgumentException("Invalid state");
        }
    }
}