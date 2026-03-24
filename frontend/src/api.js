
const BASE_URL = "http://localhost:8080/pratos"; // a porta do seu backend

export async function getPratos() {
  const response = await fetch(BASE_URL);
  if (!response.ok) throw new Error("Erro ao buscar pratos");
  return response.json();
}

export async function addPrato(prato) {
  const response = await fetch(BASE_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(prato),
  });
  if (!response.ok) throw new Error("Erro ao adicionar prato");
  return response.json();
}