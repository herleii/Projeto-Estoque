package com.estoque.network;

import com.estoque.model.Aparelho;
import com.estoque.model.TV;
import com.estoque.util.JSONUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class FuncionarioClienteTCP {
    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 7896);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Conectado ao Servidor de Estoque.");

            // Criando o aparelho para enviar
            Aparelho tv = new TV("LG", "SN-40028922", 15.5, 55);

            // Cliente empacota a mensagem
            String jsonRequest = JSONUtil.serializar(tv);
            System.out.println("Enviando JSON: " + jsonRequest);
            out.println(jsonRequest);

            // Cliente desempacota a resposta
            String jsonReply = in.readLine();
            Aparelho resposta = (Aparelho) JSONUtil.deserializar(jsonReply);

            System.out.println("Resposta Final do Servidor: " + resposta.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}