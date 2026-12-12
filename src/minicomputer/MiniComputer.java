/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minicomputer;

import java.util.Scanner;
import java.util.Locale;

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

        System.out.println("Choose storage type:");
        System.out.println("1. HDD");
        System.out.println("2. SSD");
        int type = input.nextInt();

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

        Storage storage;

        if (type == 1) {
            storage = new HDD(storageCapacity);
        } else if (type == 2) {
            storage = new SSD(storageCapacity);
        } else {
            System.out.println("Invalid storage type.");
            input.close();
            return;
        }

        Computer computer = new Computer(name, cpu, ram, storage);

        Connectable printer = new Printer("HP Printer");
        Connectable keyboard = new Keyboard("Keyboard");

        System.out.println("Computer created successfully.");

        int choice = -1;
        int amount;
        int deviceChoice;

        while (choice != 0) {

            System.out.println("\n===== MiniComputer Menu =====");

            // Phase 1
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

            // Phase 2
            System.out.println("11. Read storage");
            System.out.println("12. Write storage");
            System.out.println("13. Connect device");
            System.out.println("14. Disconnect device");
            System.out.println("15. Display connected devices");
            System.out.println("16. Replace CPU");
            System.out.println("17. Replace RAM");
            System.out.println("18. Replace storage");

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
                    computer.getRAM().displayInformation();
                    break;

                case 6:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in MB: ");
                        amount = input.nextInt();

                        if (computer.getRAM().allocateMemory(amount)) {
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

                        if (computer.getRAM().releaseMemory(amount)) {
                            System.out.println("Memory released successfully.");
                        } else {
                            System.out.println("Invalid memory release.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 8:
                    computer.getStorage().displaySpecifications();
                    break;

                case 9:
                    if (computer.isPoweredOn() == true) {

                        System.out.print("Enter amount in GB: ");
                        amount = input.nextInt();

                        if (computer.getStorage().storeData(amount)) {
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

                        if (computer.getStorage().removeData(amount)) {
                            System.out.println("Data removed successfully.");
                        } else {
                            System.out.println("Invalid remove operation.");
                        }

                    } else {
                        System.out.println("Computer is OFF.");
                    }
                    break;

                case 11:
                    computer.readStorage();
                    break;

                case 12:
                    computer.writeStorage();
                    break;

                case 13:
                    System.out.println("1. Printer");
                    System.out.println("2. Keyboard");
                    System.out.print("Choose device: ");
                    deviceChoice = input.nextInt();

                    if (deviceChoice == 1) {
                        computer.connectDevice(printer);
                    } else if (deviceChoice == 2) {
                        computer.connectDevice(keyboard);
                    } else {
                        System.out.println("Invalid device.");
                    }
                    break;

                case 14:
                    System.out.println("1. Printer");
                    System.out.println("2. Keyboard");
                    System.out.print("Choose device: ");
                    deviceChoice = input.nextInt();

                    if (deviceChoice == 1) {
                        computer.disconnectDevice(printer);
                    } else if (deviceChoice == 2) {
                        computer.disconnectDevice(keyboard);
                    } else {
                        System.out.println("Invalid device.");
                    }
                    break;

                case 15:
                    computer.displayDevices();
                    break;

                case 16:
                    if (computer.isPoweredOn() == false) {

                        input.nextLine();

                        System.out.print("Enter new CPU model: ");
                        String newModel = input.nextLine();

                        System.out.print("Enter number of cores: ");
                        int newCores = input.nextInt();

                        System.out.print("Enter clock speed: ");
                        double newSpeed = input.nextDouble();

                        if (newCores > 0 && newSpeed > 0) {
                            CPU newCPU = new CPU(newModel, newCores, newSpeed);
                            computer.replaceCPU(newCPU);
                        } else {
                            System.out.println("Invalid CPU specifications.");
                        }

                    } else {
                        System.out.println("Turn OFF the computer first.");
                    }
                    break;

                case 17:
                    if (computer.isPoweredOn() == false) {

                        System.out.print("Enter new RAM capacity (MB): ");
                        int newCapacity = input.nextInt();

                        if (newCapacity > 0) {
                            RAM newRAM = new RAM(newCapacity);
                            computer.replaceRAM(newRAM);
                        } else {
                            System.out.println("Invalid capacity.");
                        }

                    } else {
                        System.out.println("Turn OFF the computer first.");
                    }
                    break;

                case 18:
                    if (computer.isPoweredOn() == false) {

                        System.out.println("1. HDD");
                        System.out.println("2. SSD");
                        System.out.print("Choose storage type: ");
                        int newType = input.nextInt();

                        System.out.print("Enter new capacity (GB): ");
                        int newStorageCapacity = input.nextInt();

                        if (newStorageCapacity <= 0) {
                            System.out.println("Invalid capacity.");

                        } else if (newType == 1) {
                            computer.replaceStorage(new HDD(newStorageCapacity));

                        } else if (newType == 2) {
                            computer.replaceStorage(new SSD(newStorageCapacity));

                        } else {
                            System.out.println("Invalid storage type.");
                        }

                    } else {
                        System.out.println("Turn OFF the computer first.");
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
