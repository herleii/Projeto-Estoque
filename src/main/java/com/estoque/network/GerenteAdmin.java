package com.estoque.network;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class GerenteAdmin {
    public static void main(String[] args) {
        try (DatagramSocket ds = new DatagramSocket();
             Scanner scanner = new Scanner(System.in)) {

            InetAddress grupo = InetAddress.getByName("239.0.0.1");
            System.out.println("Painel do Gerente (UDP). Digite o aviso para o estoque:");

            while (true) {
                System.out.print("> ");
                String nota = "AVISO DO GERENTE: " + scanner.nextLine();
                byte[] b = nota.getBytes();

                DatagramPacket pkg = new DatagramPacket(b, b.length, grupo, 12347);
                ds.send(pkg);
                System.out.println("Aviso disparado via Multicast!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}