# Planejamento do meu projeto - Lanchonete 

Neste arquivo, eu listei como organizei as informações e quais regras eu criei para o sistema não dar erro e funcionar direito, conforme o que foi pedido.

---

## Exercício da Lanchonete
Esse foi o mais completo, onde eu fiz um cardápio e depois a venda.

**O que o sistema guarda (Tabelas):**
* **Produto:** O nome do lanche/bebida, a descrição e o preço.
* **Pedido:** Uma lista com todos os itens que o cliente escolheu e o valor total da conta.

**Regras que eu criei:**
* **Cadastro Primeiro:** Só dá para vender o que eu cadastrei antes no cardápio. Se eu tentar vender algo que não existe, o sistema dá erro.
* **Vários Itens:** Eu fiz um jeito do usuário ir adicionando produtos um por um até ele cansar e digitar 'fim'.
* **Conta Automática:** O sistema soma o preço de tudo sozinho para não ter erro no valor total.
* **Faturamento:** Eu criei uma parte que soma todas as vendas que eu fiz no dia para saber quanto eu ganhei no total.
* **Bloqueio:** O preço não pode ser negativo e o nome do produto é obrigatório.

---

## Como eu organizei o código
Eu usei o padrão **MVC** para deixar as pastas separadas:
* **Model:** Onde ficam as informações dos produtos, livros e clientes.
* **Controller:** Onde fica a "mágica" de fazer as contas e procurar os itens nas listas.
* **View:** Onde eu usei o Scanner para conversar com quem está usando o programa.

---

## 👤 Autor
* **Rhuan de Carvalho** - *Desenvolvedor do Projeto*
* Disciplina: Estrutura de Sistemas e Aplicações