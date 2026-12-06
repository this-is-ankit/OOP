package oop.lec5.Interfaces;

public class PowerEngine implements Engine{

    @Override
    public void start() {
        System.out.println("PowerEngine started");
    }

    @Override
    public void stop() {
        System.out.println("PowerEngine Stopped");
    }

    @Override
    public void acc() {
        System.out.println("Power engine accelerated");
    }
}
