package airConditioner;

public class AirConditioner {
    private boolean isDeviceOn;
    private int temperature = 16;

    public void turnOnDevice(){
        isDeviceOn = true;
    }

    public void turnOffDevice(){
        isDeviceOn = false;
    }

    public boolean isOn(){
        return isDeviceOn;
    }

    public int getTemperature(){
        return temperature;
    }

    public void increaseTemperature() {
        if (isDeviceOn && temperature < 30) {
            temperature = temperature + 1;
        }
    }

    public void decreaseTemperature() {
        if (isDeviceOn && temperature > 16) {
            temperature = temperature - 1;
        }
    }
}