public class MyInfo {
    public static void main (String[] args) {
        Car car1 = new Car();
        car1.setBrand("Toyota");
        car1.start();
        car1.drive();

        Airplane airplane1 = new Airplane();
        airplane1.setBrand("F-16");
        airplane1.start();
        airplane1.flying();
    }
}
    // parent
    class Vehicle {
        private String brand;

        public void setBrand(String newBrand) {
            brand = newBrand;
        }

        public String getBrand() {
            return brand;
        }

        void start() {
            System.out.println(this.brand + "is starting...");
        }
    }

    // child
    class Car extends Vehicle {
        void drive() {
            System.out.println(getBrand()+ " is driving on the road");
        }
    }

    class Airplane extends Vehicle {
        void flying() {
            System.out.println(getBrand() + " is flying in the sky");
        }
    }