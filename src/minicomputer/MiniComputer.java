/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minicomputer;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author AL_mohtar
 */
public class MiniComputer {


    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       input.useLocale(Locale.US);

        System.out.println("Welcome to MiniComputer Simulator");

        System.out.print("Enter computer name: ");
        String name = input.nextLine();

        System.out.print("Enter CPU model: ");
        String model = input.nextLine();

        System.out.print("Enter number of cores: ");
        int cores = input.nextInt();

        System.out.print("Enter clock speed (GHz): ");
        double speed = input.nextDouble();

        System.out.print("Enter RAM capacity (MB): ");
        int ramCapacity = input.nextInt();

        input.nextLine();

        System.out.print("Enter storage device name: ");
        String deviceName = input.nextLine();

        System.out.print("Enter storage capacity (GB): ");
        int storageCapacity = input.nextInt();

        if (cores <= 0 || speed <= 0 || ramCapacity <= 0
                || storageCapacity <= 0) {

            System.out.println("Invalid specifications.");
            input.close();
            return;
        }

        CPU cpu = new CPU(model, cores, speed);
        RAM ram = new RAM(ramCapacity);
        Storage storage = new Storage(deviceName, storageCapacity);

        Computer computer = new Computer(name, cpu, ram, storage);

        System.out.println("Computer created successfully.");

        int choice = -1;
        int amount;

        while (choice != 0) {

            System.out.println("\n===== MiniComputer Menu =====");
            System.out.println("1. Power ON");
            System.out.println("2. Power OFF");
            System.out.println("3. Display computer specifications");
            System.out.println("4. Display power status");
            System.out.println("5. Display RAM information");
            System.out.println("6. Allocate RAM");
            System.out.println("7. Release RAM");
            System.out.println("8. Display storage information");
            System.out.println("9. Store data");
            System.out.println("10. Remove data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    computer.powerOn();
                    break;

                case 2:
                    computer.shutDown();
                    break;

                case 3:
                    computer.displaySpecifications();
                    break;

                case 4:
                    computer.displayPowerStatus();
                    break;

                case 5:
                    ram.displayInformation();
                    break;

                case 6:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in MB: ");
                        amount = input.nextInt();

                        if (ram.allocateMemory(amount) == true) {
                            System.out.println("Memory allocated successfully.");
                        } else {
                            System.out.println("Invalid memory allocation.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 7:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in MB: ");
                        amount = input.nextInt();

                        if (ram.releaseMemory(amount) == true) {
                            System.out.println("Memory released successfully.");
                        } else {
                            System.out.println("Invalid memory release.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 8:
                    storage.displaySpecifications();
                    break;

                case 9:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in GB: ");
                        amount = input.nextInt();

                        if (storage.storeData(amount) == true) {
                            System.out.println("Data stored successfully.");
                        } else {
                            System.out.println("Invalid storage operation.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 10:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in GB: ");
                        amount = input.nextInt();

                        if (storage.removeData(amount) == true) {
                            System.out.println("Data removed successfully.");
                        } else {
                            System.out.println("Invalid remove operation.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
    
}
