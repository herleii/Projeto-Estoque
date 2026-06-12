package com.estoque.api.controller;

import com.estoque.api.model.Aparelho;
import com.estoque.api.model.Deposito;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumidorEstoque {

    private final Deposito deposito;
    private final ObjectMapper objectMapper; // Conversor de JSON do Spring

    public ConsumidorEstoque(Deposito deposito, ObjectMapper objectMapper) {
        this.deposito = deposito;
        this.objectMapper = objectMapper;
    }

    // Fica escutando a fila 'estoque_queue'
    @RabbitListener(queues = "estoque_queue")
    public void receberMensagem(String jsonRecebido) {
        System.out.println("\n[!] Nova mensagem detectada na fila do RabbitMQ!");

        try {
            // Converte o texto JSON de volta para o objeto Java (TV ou Rádio)
            Aparelho aparelho = objectMapper.readValue(jsonRecebido, Aparelho.class);
            deposito.adicionarAparelho(aparelho);

            System.out.println("[✓] Processando e salvando no banco: " + aparelho.getNumeroSerie());
            System.out.println("[✓] Total no estoque agora: " + deposito.getAparelhos().size());

        } catch (Exception e) {
            System.err.println("Erro ao processar a mensagem: " + e.getMessage());
        }
    }
}