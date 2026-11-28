/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author AL_mohtar
 */
public class RAM {

    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {

        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 1024;
        }

        usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(int amount) {

        if (amount > 0 && amount <= getAvailableMemory()) {
            usedMemory = usedMemory + amount;
            return true;
        } else {
            return false;
        }
    }

    public boolean releaseMemory(int amount) {

        if (amount > 0 && amount <= usedMemory) {
            usedMemory = usedMemory - amount;
            return true;
        } else {
            return false;
        }
    }

    public void displayInformation() {
        System.out.println("Total RAM: " + totalCapacity + " MB");
        System.out.println("Used RAM: " + usedMemory + " MB");
        System.out.println("Available RAM: " + getAvailableMemory() + " MB");
    }
}

