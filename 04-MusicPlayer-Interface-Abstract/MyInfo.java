interface Playable {
    void play();
}

abstract class MusicDevice {
    protected String brand;

    void info() {
        System.out.println("Device playing " + brand);
    }

    abstract void connect();
}

class CDPlayer extends MusicDevice implements Playable {

    // 1. โดนบังคับมาจากแม่ (MusicDevice) ให้เขียนวิธี connect()
    public void connect() {
        System.out.println("Connecting CD...");
    }

    // 2. โดนบังคับมาจากสัญญา (Playable) ให้เขียนวิธี play()
    public void play() {
        System.out.println("Playing from CD");
    }

}

class Smartphone extends MusicDevice implements Playable {

    // 1. โดนบังคับมาจากแม่ (MusicDevice) ให้เขียนวิธี connect()
    public void connect() {
        System.out.println("Connecting in Bluetooth...");
    }

    // 2. โดนบังคับมาจากสัญญา (Playable) ให้เขียนวิธี play()
    public void play() {
        System.out.println("Playing Music by Spotify");
    }
}

public class MyInfo {
    public static void main (String[] args) {
        CDPlayer myCD = new CDPlayer();
        myCD.brand = "Sony";
        myCD.info();
        myCD.connect();
        myCD.play();

        Smartphone myPhone = new Smartphone();
        myPhone.brand = "Samsung";
        myPhone.info();
        myPhone.connect();
        myPhone.play();
    }
    
}