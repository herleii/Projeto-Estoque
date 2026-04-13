package com.estoque.io;

import com.estoque.model.Aparelho;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class AparelhoOutputStream extends OutputStream {
    private DataOutputStream dos;

    public AparelhoOutputStream(Aparelho[] aparelhos, int numObjetos, OutputStream destino) throws IOException {
        this.dos = new DataOutputStream(destino);

        dos.writeInt(numObjetos);

        for (int i = 0; i < numObjetos; i++) {
            Aparelho a = aparelhos[i];
            byte[] bMarca = a.getMarca().getBytes();
            byte[] bSerie = a.getNumeroSerie().getBytes();

            // Grava o tamanho (em bytes) de 3 atributos
            dos.writeInt(bMarca.length);
            dos.writeInt(bSerie.length);
            dos.writeInt(8); // Tamanho fixo do tipo double em Java

            // Grava os dados em si
            dos.write(bMarca);
            dos.write(bSerie);
            dos.writeDouble(a.getPeso());
        }
    }

    @Override
    public void write(int b) throws IOException {
        dos.write(b);
    }
}