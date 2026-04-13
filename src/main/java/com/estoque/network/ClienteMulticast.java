package com.estoque.network;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class ClienteMulticast {
    public static void main(String[] args) {
        try (MulticastSocket mcs = new MulticastSocket(12347)) {
            System.out.println("Terminal do Funcionário (Multicast) iniciado...");
            InetAddress grp = InetAddress.getByName("239.0.0.1");
            mcs.joinGroup(grp);
            System.out.println("Aguardando notas informativas do Gerente...\n");

            while (true) {
                byte[] rec = new byte[256];
                DatagramPacket pkg = new DatagramPacket(rec, rec.length);
                mcs.receive(pkg);
                String data = new String(pkg.getData(), 0, pkg.getLength());
                System.out.println(">>> MENSAGEM RECEBIDA: " + data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}