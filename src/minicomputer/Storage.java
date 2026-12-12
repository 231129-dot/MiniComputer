/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author AL_mohtar
 */
public abstract class Storage {

    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {

        this.deviceName = deviceName;

        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 128;
        }

        usedCapacity = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(int amount) {

        if (amount > 0 && amount <= getAvailableCapacity()) {
            usedCapacity = usedCapacity + amount;
            return true;
        } else {
            return false;
        }
    }

    public boolean removeData(int amount) {

        if (amount > 0 && amount <= usedCapacity) {
            usedCapacity = usedCapacity - amount;
            return true;
        } else {
            return false;
        }
    }

    public void displaySpecifications() {
        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " GB");
    }

    public abstract void readData();

    public abstract void writeData();
}

