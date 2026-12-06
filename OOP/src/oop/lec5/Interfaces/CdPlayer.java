package oop.lec5.Interfaces;

public class CdPlayer implements Media{

    @Override
    public void start() {
        System.out.println("Rock music started from the CD");
    }

    @Override
    public void stop() {
        System.out.println("Music stopped playing from the CD");
    }
}
