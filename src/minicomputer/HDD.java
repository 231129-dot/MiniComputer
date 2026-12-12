/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

public class HDD extends Storage {

    public HDD(int totalCapacity) {
        super("HDD", totalCapacity);
    }

    @Override
    public void readData() {
        System.out.println("HDD reading data at 100 MB/s.");
    }

    @Override
    public void writeData() {
        System.out.println("HDD writing data at 80 MB/s.");
    }
}
