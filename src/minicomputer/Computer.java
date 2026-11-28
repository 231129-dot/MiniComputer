/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author AL_mohtar
 */
public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;

        poweredOn = false;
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
}

