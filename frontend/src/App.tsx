import { useState, useEffect } from "react";
import { getPratos, addPrato } from "./api";

interface Prato {
  id: number;
  nome: string;
  preco: number;
}

function App() {
  const [pratos, setPratos] = useState<Prato[]>([]);
  const [nome, setNome] = useState("");
  const [preco, setPreco] = useState("");

  useEffect(() => {
    getPratos().then(setPratos).catch(console.error);
  }, []);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      const novoPrato = await addPrato({ nome, preco: parseFloat(preco) });
      setPratos([...pratos, novoPrato]); // adiciona à lista
      setNome("");
      setPreco("");
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div>
      <h1>Cardápio</h1>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Nome do prato"
          value={nome}
          onChange={(e) => setNome(e.target.value)}
        />
        <input
          placeholder="Preço"
          type="number"
          value={preco}
          onChange={(e) => setPreco(e.target.value)}
        />
        <button type="submit">Adicionar prato</button>
      </form>

      <ul>
        {pratos.map((p) => (
          <li key={p.id}>{p.nome} - {p.preco}</li>
        ))}
      </ul>
    </div>
  );
}

export default App;