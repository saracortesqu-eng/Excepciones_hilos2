package org.example;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(100.0);

        Thread cajero1 = new Thread(new Cajero(cuenta, 50.0), "Cajero-1");
        Thread cajero2 = new Thread(new Cajero(cuenta, 60.0), "Cajero-2");
        Thread cajero3 = new Thread(new Cajero(cuenta, 30.0), "Cajero-3");

        cajero1.start();
        cajero2.start();
        cajero3.start();

        try {
            cajero1.join();
            cajero2.join();
            cajero3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}