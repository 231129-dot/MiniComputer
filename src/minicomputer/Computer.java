/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

import java.util.ArrayList;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private ArrayList<Connectable> devices;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;

        poweredOn = false;
        devices = new ArrayList<Connectable>();
    }

    public String getName() {
        return name;
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void powerOn() {

        if (poweredOn == false) {
            poweredOn = true;
            cpu.resetRegisters();
            System.out.println("Computer powered ON.");
        } else {
            System.out.println("Computer is already ON.");
        }
    }

    public void shutDown() {

        if (poweredOn == true) {
            poweredOn = false;
            cpu.resetRegisters();

            int used = ram.getUsedMemory();

            if (used > 0) {
                ram.releaseMemory(used);
            }

            System.out.println("Computer powered OFF.");
        } else {
            System.out.println("Computer is already OFF.");
        }
    }

    public void displayPowerStatus() {

        if (poweredOn == true) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
    }

    public void displaySpecifications() {

        System.out.println("Computer Name: " + name);

        System.out.println("CPU Specifications:");
        cpu.displaySpecifications();

        System.out.println("RAM Information:");
        ram.displayInformation();

        System.out.println("Storage Specifications:");
        storage.displaySpecifications();

        displayPowerStatus();
    }

    // Phase 2

    public void connectDevice(Connectable device) {

        if (device.isConnected() == false) {
            devices.add(device);
            device.connect();
        } else {
            System.out.println("Device is already connected.");
        }
    }

    public void disconnectDevice(Connectable device) {

        if (devices.contains(device)) {
            device.disconnect();
            devices.remove(device);
        } else {
            System.out.println("Device is not connected.");
        }
    }

    public void displayDevices() {

        if (devices.size() == 0) {
            System.out.println("No connected devices.");
        } else {
            for (int i = 0; i < devices.size(); i++) {
                System.out.println(devices.get(i).getName());
            }
        }
    }

    public void replaceCPU(CPU newCPU) {

        if (poweredOn == false) {
            cpu = newCPU;
            System.out.println("CPU replaced successfully.");
        } else {
            System.out.println("Turn OFF the computer first.");
        }
    }

    public void replaceRAM(RAM newRAM) {

        if (poweredOn == false) {
            ram = newRAM;
            System.out.println("RAM replaced successfully.");
        } else {
            System.out.println("Turn OFF the computer first.");
        }
    }

    public void replaceStorage(Storage newStorage) {

        if (poweredOn == false) {
            storage = newStorage;
            System.out.println("Storage replaced successfully.");
        } else {
            System.out.println("Turn OFF the computer first.");
        }
    }

    public void readStorage() {

        if (poweredOn == true) {
            storage.readData();
        } else {
            System.out.println("Computer is OFF.");
        }
    }

    public void writeStorage() {

        if (poweredOn == true) {
            storage.writeData();
        } else {
            System.out.println("Computer is OFF.");
        }
    }
}

