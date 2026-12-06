package oop.lec5.Interfaces;

public class ElectricEngine implements Engine{

    @Override
    public void start() {
        System.out.println("ElectricEngine started");
    }

    @Override
    public void stop() {
        System.out.println("ElectricEngine Stopped");
    }

    @Override
    public void acc() {
        System.out.println("ElectricEngine accelerated");
    }
}
