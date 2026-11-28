/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author AL_mohtar
 */
public class CPU {
    
    private String model;
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, double clockSpeed) {

        this.model = model;

        if (cores > 0) {
            this.cores = cores;
        } else {
            this.cores = 1;
        }

        if (clockSpeed > 0) {
            this.clockSpeed = clockSpeed;
        } else {
            this.clockSpeed = 1.0;
        }

        accumulator = 0;
        programCounter = 0;
    }

    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public void displaySpecifications() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + cores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
    }
}

