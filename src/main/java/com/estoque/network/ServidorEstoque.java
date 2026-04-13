package com.estoque.network;

import com.estoque.model.Aparelho;
import com.estoque.util.JSONUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorEstoque {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(7896)) {
            System.out.println("Servidor de Estoque Central Rodando na porta 7896...");

            while (true) {
                Socket cliente = server.accept();
                System.out.println("Novo funcionário conectado!");

                // O Servidor deve ser Multi-threaded
                new Thread(() -> {
                    try {
                        BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                        PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);

                        // Servidor desempacota a requisição
                        String requestJson = in.readLine();
                        System.out.println("JSON Recebido do Cliente: " + requestJson);

                        Aparelho aparelho = (Aparelho) JSONUtil.deserializar(requestJson);

                        // Lógica: Processa a entrada do aparelho no estoque
                        aparelho.setMarca(aparelho.getMarca() + " [ESTOQUE ATUALIZADO]");

                        // Servidor empacota o reply
                        String replyJson = JSONUtil.serializar(aparelho);
                        out.println(replyJson);

                        cliente.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}