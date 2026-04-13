package com.estoque.testes;

import com.estoque.model.Aparelho;
import com.estoque.model.Radio;
import com.estoque.model.TV;
import com.estoque.io.AparelhoInputStream;
import com.estoque.io.AparelhoOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainTesteStreams {
    public static void main(String[] args) throws Exception {
        Aparelho[] estoque = {
                new TV("Samsung", "SN-111", 12.0, 50),
                new Radio("Sony", "SN-222", 1.5, true)
        };

        System.out.println("Gravando aparelhos no arquivo...");
        FileOutputStream fos = new FileOutputStream("estoque.bin");
        AparelhoOutputStream aos = new AparelhoOutputStream(estoque, 2, fos);
        fos.close();
        System.out.println("Arquivo gravado com sucesso!\n");

        System.out.println("Lendo aparelhos do arquivo (Desempacotando via Stream Manual):");
        FileInputStream fis = new FileInputStream("estoque.bin");
        AparelhoInputStream ais = new AparelhoInputStream(fis);
        ais.lerEImprimirAparelhos();
        fis.close();
    }
}
