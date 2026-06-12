const URL_BASE = "http://localhost:8080/api";

console.log("--- CLIENTE JAVASCRIPT (NODE) ---");

// Montando um Rádio (Passagem por valor em JSON)
const novoRadio = {
    tipo: "radio", // Identificador para a API Java
    marca: "JBL",
    numeroSerie: "SN-NODE-2026",
    peso: 1.2,
    fabricante: {
        nome: "Harman International",
        pais: "EUA"
    },
    possuiBluetooth: true
};

async function executarCliente() {
    try {
        // 1. Adicionar Aparelho (POST)
        console.log("\n[1] Adicionando Rádio via API...");
        let resAdd = await fetch(`${URL_BASE}/aparelhos`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(novoRadio)
        });
        let textoAdd = await resAdd.text();
        console.log("Resposta do Servidor:", textoAdd);

        // 2. Listar todos os aparelhos do banco (GET)
        console.log("\n[2] Listando todo o estoque...");
        let resList = await fetch(`${URL_BASE}/relatorios/listar`);
        let jsonList = await resList.json();
        console.log("Resposta do Servidor (JSON puro):");
        console.log(jsonList);

    } catch (erro) {
        console.error("Erro na comunicação com a API:", erro);
    }
}

executarCliente();