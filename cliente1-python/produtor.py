import pika
import json

print("--- CLIENTE PYTHON (PRODUTOR MQ) ---")

# 1. Conecta no intermediário (RabbitMQ) na porta padrão 5672
connection = pika.BlockingConnection(pika.ConnectionParameters('localhost'))
channel = connection.channel()

# 2. Garante que a fila 'estoque_queue' existe
channel.queue_declare(queue='estoque_queue', durable=True)

# 3. Monta a TV (Mantendo a mesma estrutura JSON)
nova_tv = {
    "tipo": "tv",
    "marca": "Samsung",
    "numeroSerie": "SN-RABBIT-2026",
    "peso": 12.0,
    "fabricante": {"nome": "Samsung", "pais": "Coreia"},
    "polegadas": 55
}

# 4. Publica a mensagem na fila
channel.basic_publish(
    exchange='',
    routing_key='estoque_queue',
    body=json.dumps(nova_tv),
    properties=pika.BasicProperties(
        delivery_mode=2,  # Garante que a mensagem seja persistente na fila
    )
)

print(f"[✓] TV {nova_tv['numeroSerie']} enviada para a fila de estoque com sucesso!")
connection.close()