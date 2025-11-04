package ru.demo.interference1;

public class StateObject {
    private int i;

    synchronized void increment(){
        i++;
    }

    public int getI(){
        return i;
    }
}
