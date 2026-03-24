public class MyInfo {

    public static void main (String[] args) {
        Car myCar = new Car();
        myCar.setBrand("Toyota");
        myCar.setSpeed(120);

        myCar.displayInfo();

        Car car2 = new Car();
        car2.setBrand("Honda");
        car2.setSpeed(90);

        car2.displayInfo();

        Car car3 = new Car();
        car3.setBrand("BM");
        car3.setSpeed(0);

        car3.displayInfo();
    }
}

class Car {
    private String brand;
    private int speed;

    public void setBrand(String newbrand) {
        brand = newbrand;
    }

    public void setSpeed(int newSpeed) {
        if (newSpeed > 0) {
            speed = newSpeed;
        } else {
            System.out.println("Invalid speed!");
        }
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void displayInfo() {
        System.out.println("Car brand: " + brand + ", Speed: " + speed + "km/h");
    }
}