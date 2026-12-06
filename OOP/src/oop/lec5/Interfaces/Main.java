package oop.lec5.Interfaces;

public class Main {
    public static void main(String[] args) {
//        Car car = new Car();
//        car.acc();
//        car.start();
//        car.stop();
//        car.brake();
//
//        Media carMedia = new Car();
//        carMedia.start();

        NiceCar car = new NiceCar();
        car.start();
        car.startMusic();
        ElectricEngine e = new ElectricEngine();
        car.upgradeEngine(e);

        car.start();
        car.startMusic();
    }
}
