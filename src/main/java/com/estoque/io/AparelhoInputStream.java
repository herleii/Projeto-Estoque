package com.estoque.io;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class AparelhoInputStream extends InputStream {
    private DataInputStream dis;

    public AparelhoInputStream(InputStream origem) {
        this.dis = new DataInputStream(origem);
    }

    public void lerEImprimirAparelhos() throws IOException {
        int total = dis.readInt();
        System.out.println("Lendo " + total + " objetos do stream...");

        for (int i = 0; i < total; i++) {
            int tamMarca = dis.readInt();
            int tamSerie = dis.readInt();
            int tamPeso = dis.readInt();

            byte[] bMarca = new byte[tamMarca];
            dis.readFully(bMarca);

            byte[] bSerie = new byte[tamSerie];
            dis.readFully(bSerie);

            double peso = dis.readDouble();

            System.out.println("- Lido via Stream: Marca=" + new String(bMarca) +
                    ", Série=" + new String(bSerie) +
                    ", Peso=" + peso + "kg");
        }
    }

    @Override
    public int read() throws IOException {
        return dis.read();
    }
}