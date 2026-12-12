/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

public class Keyboard implements Connectable {

    private String name;
    private boolean connected;

    public Keyboard(String name) {
        this.name = name;
        connected = false;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println("Keyboard connected.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("Keyboard disconnected.");
    }
}
