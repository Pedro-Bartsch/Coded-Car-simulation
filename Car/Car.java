public class Car {
 
    private int speed;
    private int gear;
    private String direction;
    private boolean turnedOn = false;

    public boolean turnOn(){
        if (gear != 0 || speed != 0) return false;
        turnedOn = true;
        return true;
    }
    public boolean turnOff(){
        if (gear != 0 || speed != 0) return false;
        turnedOn = false;
        return true;
    }


    public void accelerate(){
        if(!turnedOn || gear == 0) return;
        this.speed ++;

        if (!gearLimitSpeed()){
            this.speed --;
        }

    }
    public void deaccelerate(){
        if(!turnedOn || gear == 0) return;
        if (speed > 0){
            this.speed --;
        } 
        return;
    }

    public boolean changeGear(int newGear){
        if(!turnedOn) return false;
        if (Math.abs(newGear - gear) != 1) return false;
        gear = newGear;
        return true;
    }

    public boolean turn(String direction){
        if (speed >= 40) return false;
        this.direction = direction;
        return true;
    }

    public boolean isNeutral(){
        if(gear == 0){
            return true;

        }
        return false;
    }

    public int getSpeed(){
        return speed;
    }

    public int getGear(){
        return gear;
    }

    public boolean gearLimitSpeed(){
        if (this.gear == 0){
            if (speed > 0) {
                return false;
            }
        } else if(this.gear == 1){
            if(speed < 0 || speed > 20){
                return false;
            } 
            return true;
        } else if (this.gear == 2){
            if(speed <= 20 || speed > 40){
                return false;
            }
            return true;
        } else if(this.gear == 3){
            if(speed <= 40 || speed > 60){
                return false;
            }
            return true;
        } else if(this.gear == 4){
            if(speed <= 60 || speed > 80){
                return false;
            }
            return true;
        } else if(this.gear == 5){
            if(speed <= 80 || speed > 100){
                return false;
            }
            return true;
        } else if(this.gear == 6){
            if(speed <= 100 || speed > 120){
                return false;
            }
            return true;
        } else {
            return false;
        }
        return true;
    }
    public boolean enterNeutral(){
        if (!turnedOn) return false;
        if (speed != 0) return false;
        if (gear == 0) return false;

        gear = 0;
        return true;
    }
}
