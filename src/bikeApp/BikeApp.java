package bikeApp;

public class BikeApp {
    private boolean isBikeOn;
    private int gear = 1;
    private int speed;

    public boolean isOn(){
        return isBikeOn;
    }

    public void turnOnBike(){
        isBikeOn = true;
    }

    public void turnOffBike(){
        isBikeOn = false;
    }

    public int checkSpeed(){
        return speed;
    }

    public int getCurrentGear(){
        return gear;
    }

    public void accelerate(){
        if(gear == 1){
            speed = speed + 1;
            if(speed > 20) gear = 2;
        }
        else if(gear == 2){
            speed = speed + 2;
            if(speed > 30) gear = 3;
        }
        else if(gear == 3){
            speed = speed + 3;
            if(speed > 40) gear = 4;
        }
        else{
            speed = speed + 4;
        }
    }

    public void decelerate(){
        if(gear == 4){
            speed = speed - 4;
            if(speed <= 40) gear = 3;
        }
        else if(gear == 3){
            speed = speed - 3;
            if(speed <= 30) gear = 2;
        }
        else if(gear == 2){
            speed = speed - 2;
            if(speed <= 20) gear = 1;
        }
        else{
            speed = speed - 1;
        }

        if(speed < 0){
            speed = 0;
        }
    }
}