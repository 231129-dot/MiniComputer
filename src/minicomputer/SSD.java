/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

public class SSD extends Storage {

    public SSD(int totalCapacity) {
        super("SSD", totalCapacity);
    }

    @Override
    public void readData() {
        System.out.println("SSD reading data at 550 MB/s.");
    }

    @Override
    public void writeData() {
        System.out.println("SSD writing data at 500 MB/s.");
    }
}
