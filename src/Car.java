public class Car {
    private int currentSpeed = 0;

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(int currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public Car() {
    }

    public Car(int currentSpeed) {
        this.currentSpeed = currentSpeed;
    }
    public void accelerate(){
        currentSpeed += 10;
        System.out.println("Car accelerates by default: " +currentSpeed+" km/h");
        System.out.println("currentSpeed: "+currentSpeed+" km/h"+"\n");

    }
    public void accelerate(int speed){
        int tocDo = currentSpeed + speed;
        System.out.println("Car accelerates by "+speed+" km/h" );
        System.out.println("currentSpeed: "+ tocDo+" km/h "+"\n");
    }
    public void accelerate(int speed, int seconds){
        System.out.println("Car accelerates "+speed+" km/h " );
        System.out.println("currentSpeed: "+speed*seconds+" km/h "+"\n");
    }

    static void main(String[] args) {
        Car car = new Car();
        car.accelerate();
        car.accelerate(20);
        car.accelerate(25, 2);
    }
}
