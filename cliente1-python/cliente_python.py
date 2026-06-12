import requests
import time

URL_BASE = "http://localhost:8080/api"

print("--- CLIENTE PYTHON ---")

# Montando uma TV (Passagem por valor em JSON)
nova_tv = {
    "tipo": "tv",  # Identificador para a API Java saber qual classe instanciar
    "marca": "LG",
    "numeroSerie": "SN-PYTHON-2026",
    "peso": 15.5,
    "fabricante": {
        "nome": "LG Electronics",
        "pais": "Coreia do Sul"
    },
    "polegadas": 65
}

# 1. Adicionar Aparelho (POST)
print("\n[1] Adicionando TV via API...")
resposta = requests.post(f"{URL_BASE}/aparelhos", json=nova_tv)
print(f"Resposta do Servidor: {resposta.text}")

time.sleep(1)

# 2. Contar Aparelhos (GET)
print("\n[2] Consultando total no estoque...")
resposta = requests.get(f"{URL_BASE}/relatorios/contar")
print(f"Resposta do Servidor: {resposta.text}")